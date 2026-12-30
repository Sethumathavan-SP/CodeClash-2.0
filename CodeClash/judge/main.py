from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from pathlib import Path
import os
import subprocess
import uuid
import shutil
import time

app = FastAPI(title="CodeClash Judge API")

ROOTFS = Path("/judge/rootfs")
SUBMISSIONS = ROOTFS / "submissions"
COMPILE_LIMIT_MS = 10000

FILENAMES = {
    "python": "main.py",
    "javascript": "main.js",
    "java": "Main.java",
    "cpp": "main.cpp",
}


class ExecuteRequest(BaseModel):
    language: str
    sourceCode: str
    stdin: str = ""
    timeLimit: int = 8000
    memoryLimit: int = 256


def run_nsjail(command, stdin, time_limit, workdir):
    os.chown(workdir, 65534, 65534)  # lets the compiler write here

    nsjail_command = [
        "nsjail",
        "--mode", "o",
        "--really_quiet",
        "--user", "65534:65534",
        "--group", "65534:65534",
        "--chroot", str(ROOTFS),
        "--tmpfsmount", "/submissions",  # hides other submissions
        "--bindmount", f"{workdir}:/submissions/{workdir.name}",
        "--bindmount", "/dev/null",
        "--bindmount_ro", "/dev/urandom",
        "--tmpfsmount", "/tmp",
        "--env", "PATH=/usr/bin:/bin",
        "--rlimit_fsize", "64",     # MB; the default of 1 is small for compilers
        "--rlimit_nofile", "256",   # the default of 32 is small for Java
        "--time_limit", str(max(1, (time_limit + 999) // 1000)),
        "--",
        *command
    ]

    return subprocess.run(
        nsjail_command,
        input=stdin,
        capture_output=True,
        text=True,
        errors="replace",
        timeout=time_limit / 1000 + 3
    )


@app.get("/health")
def health():
    return {"status": "healthy"}


@app.post("/execute")
def execute(request: ExecuteRequest):
    language = request.language.lower()

    if language not in FILENAMES:
        raise HTTPException(400, "Unsupported language")

    submission_id = str(uuid.uuid4())
    workdir = SUBMISSIONS / submission_id
    workdir.mkdir(parents=True)

    # Path as visible inside NSJail
    jailed_dir = f"/submissions/{submission_id}"
    source = f"{jailed_dir}/{FILENAMES[language]}"

    compile_command = None
    if language == "python":
        run_command = ["/usr/bin/python3", source]
    elif language == "javascript":
        run_command = ["/usr/bin/node", source]
    elif language == "java":
        compile_command = ["/usr/bin/javac", source]
        run_command = ["/usr/bin/java", f"-Xmx{request.memoryLimit}m",
                       "-cp", jailed_dir, "Main"]
    else:
        compile_command = ["/usr/bin/g++", source, "-o", f"{jailed_dir}/main"]
        run_command = [f"{jailed_dir}/main"]

    try:
        (workdir / FILENAMES[language]).write_text(request.sourceCode)

        if compile_command:
            compiled = run_nsjail(compile_command, "", COMPILE_LIMIT_MS, workdir)
            if compiled.returncode != 0:
                return {
                    "stdout": compiled.stdout,
                    "stderr": compiled.stderr,
                    "exitCode": compiled.returncode,
                    "timedOut": False,
                    "compileFailed": True
                }

        start_time = time.perf_counter()
        result = run_nsjail(run_command, request.stdin, request.timeLimit, workdir)
        execution_time = int((time.perf_counter() - start_time) * 1000)

        return {
            "stdout": result.stdout,
            "stderr": result.stderr,
            "exitCode": result.returncode,
            "timedOut": result.returncode == 137 and execution_time >= request.timeLimit,
            "compileFailed": False,
            "executionTime": execution_time
        }

    except subprocess.TimeoutExpired:
        return {
            "stdout": "",
            "stderr": "Time limit exceeded",
            "exitCode": -1,
            "timedOut": True,
            "compileFailed": False
        }

    finally:
        shutil.rmtree(workdir, ignore_errors=True)
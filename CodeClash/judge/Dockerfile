
# ---- Judge rootfs ----
FROM debian:bookworm-slim AS rootfs

RUN apt-get update && apt-get install -y --no-install-recommends \
    python3 \
    default-jdk-headless \
    g++ \
    libc6-dev \
    nodejs \
    && rm -rf /var/lib/apt/lists/*

RUN mkdir -p /submissions


# ---- NSJail builder ----
FROM debian:bookworm-slim AS nsjail-builder

RUN apt-get update && apt-get install -y --no-install-recommends \
    ca-certificates git make gcc g++ flex bison pkg-config \
    libprotobuf-dev protobuf-compiler \
    libnl-3-dev libnl-route-3-dev libcap-dev libseccomp-dev \
    && rm -rf /var/lib/apt/lists/*

RUN git clone https://github.com/google/nsjail.git /tmp/nsjail \
    && cd /tmp/nsjail \
    && make \
    && cp nsjail /usr/local/bin/nsjail


# ---- Final judge service ----
FROM debian:bookworm-slim

RUN apt-get update && apt-get install -y --no-install-recommends \
    ca-certificates \
    libprotobuf32 \
    libnl-3-200 \
    libnl-route-3-200 \
    libcap2 \
    libseccomp2 \
    python3 python3-venv \
    && rm -rf /var/lib/apt/lists/*

# Copy compiled NSJail
COPY --from=nsjail-builder /usr/local/bin/nsjail /usr/local/bin/nsjail

# Copy language execution rootfs
COPY --from=rootfs / /judge/rootfs

RUN mkdir -p /judge/rootfs/dev \
    && touch /judge/rootfs/dev/null /judge/rootfs/dev/urandom

# Python environment
RUN python3 -m venv /opt/venv
ENV PATH="/opt/venv/bin:${PATH}"

WORKDIR /app

COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

COPY main.py .

EXPOSE 8081

CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8081"]

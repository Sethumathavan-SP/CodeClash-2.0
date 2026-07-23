import { useEffect, useState, useMemo } from "react";

export function Timer({ startEpoch, durationSeconds, onExpire }) {
  // Sync timer based on server start time + duration
  // Each client computes remaining time from (serverStartTime + duration) - now
  const endTime = useMemo(() => {
    if (startEpoch && durationSeconds) {
      return startEpoch + durationSeconds * 1000;
    }
    return null;
  }, [startEpoch, durationSeconds]);

  const [now, setNow] = useState(Date.now());

  useEffect(() => {
    if (!endTime) return;
    const tick = () => setNow(Date.now());
    const id = setInterval(tick, 1000);
    return () => clearInterval(id);
  }, [endTime]);

  const remainingMs = endTime ? Math.max(0, endTime - now) : 0;
  const expired = endTime && remainingMs <= 0 && onExpire;

  useEffect(() => {
    if (expired) onExpire();
  }, [expired, onExpire]);

  const hh = String(Math.floor(remainingMs / 3600000)).padStart(2, "0");
  const mm = String(Math.floor((remainingMs % 3600000) / 60000)).padStart(2, "0");
  const ss = String(Math.floor((remainingMs % 60000) / 1000)).padStart(2, "0");

  return (
    <>
      {hh}:{mm}:{ss}
    </>
  );
}
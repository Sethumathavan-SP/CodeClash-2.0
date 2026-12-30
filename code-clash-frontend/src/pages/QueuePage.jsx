import { useEffect, useState, useRef } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useMatchSocket } from '../context/MatchSocketContext';
import './QueuePage.css';

export function QueuePage() {
  const { user } = useAuth();
  const navigate = useNavigate();
  const { connected, seeking, matchFound, forfeit } = useMatchSocket();
  const [dots, setDots] = useState('');
  const cancelledRef = useRef(false);
  const matchedRef = useRef(false);
  const cleanupTimerRef = useRef(null);

  // Remember once we've been paired so unmount cleanup doesn't drop us from a live match.
  useEffect(() => {
    if (matchFound?.matchId) matchedRef.current = true;
  }, [matchFound]);

  // Drop out of the waiting queue if we leave without being paired.
  useEffect(() => {
    clearTimeout(cleanupTimerRef.current);
    return () => {
      // StrictMode replays effects on mount; defer cleanup so its replay does
      // not cancel the match that was just started.
      cleanupTimerRef.current = setTimeout(() => {
        if (!cancelledRef.current && !matchedRef.current) forfeit();
      }, 0);
    };
  }, [forfeit]);

  // Navigate into the arena as soon as the backend pairs us.
  useEffect(() => {
    if (matchFound?.matchId) {
      navigate(`/arena/${matchFound.matchId}`);
    }
  }, [matchFound, navigate]);

  // Animate ellipsis (cheap, non-blocking).
  useEffect(() => {
    const iv = setInterval(() => setDots((d) => (d.length >= 3 ? '' : d + '.')), 400);
    return () => clearInterval(iv);
  }, []);

  function handleCancel() {
    cancelledRef.current = true;
    forfeit(); // drop out of the waiting queue cleanly (socket bounce)
    navigate('/home');
  }

  const statusMsg = !seeking
    ? 'Match not started'
    : connected
      ? 'Searching for an opponent'
      : 'Connecting to matchmaking server';

  return (
    <div className="queue-root">
      <div className="queue-glow" />

      <div className="queue-card">
        <div className="queue-pulse-rings">
          <div className="queue-ring queue-ring-1" />
          <div className="queue-ring queue-ring-2" />
          <div className="queue-ring queue-ring-3" />
          <div className="queue-icon">⚔</div>
        </div>

        <div className="queue-info">
          <h2 className="queue-title">{statusMsg}{dots}</h2>
          <p className="queue-sub">
            {seeking
              ? `Finding a worthy opponent for ${user?.username || 'you'}…`
              : 'Start a match from the home page to join matchmaking.'}
          </p>
        </div>

        <div className="queue-stats">
          <div className="queue-stat">
            <span className="queue-stat-dot" />
            <span>Live Arena</span>
          </div>
          <div className="queue-stat">
            <span className="queue-stat-dot" />
            <span>Ranked Match</span>
          </div>
          <div className="queue-stat">
            <span className="queue-stat-dot" />
            <span>15 Min Time Limit</span>
          </div>
        </div>

        <button id="btn-cancel-queue" className="queue-cancel" onClick={handleCancel}>
          Cancel
        </button>
      </div>
    </div>
  );
}

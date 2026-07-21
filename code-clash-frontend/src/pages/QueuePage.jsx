import { useEffect, useState, useRef } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useMatchSocket } from '../context/MatchSocketContext';
import './QueuePage.css';

export function QueuePage() {
  const { user } = useAuth();
  const navigate = useNavigate();
  const { connected, matchFound, findMatch, forfeit } = useMatchSocket();
  const [dots, setDots] = useState('');
  const cancelledRef = useRef(false);
  const matchedRef = useRef(false);

  // Remember once we've been paired so unmount cleanup doesn't drop us from a live match.
  useEffect(() => {
    if (matchFound?.matchId) matchedRef.current = true;
  }, [matchFound]);

  // Start seeking when we land here.
  useEffect(() => {
    findMatch();
    // If we leave the queue still seeking and never got paired (back button, link,
    // tab switch), drop out of the waiting queue so we don't ghost-match the next player.
    return () => {
      if (!cancelledRef.current && !matchedRef.current) forfeit();
    };
  }, [findMatch]);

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

  const statusMsg = connected ? 'Searching for an opponent' : 'Connecting to matchmaking server';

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
            Finding a worthy opponent for {user?.username || 'you'}…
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

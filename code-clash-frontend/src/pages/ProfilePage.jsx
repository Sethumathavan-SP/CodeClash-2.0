import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useMatchSocket } from '../context/MatchSocketContext';
import { getUserRank } from '../api/leaderboardApi';
import './ProfilePage.css';

export function ProfilePage() {
  const { user, logout } = useAuth();
  const { startMatch } = useMatchSocket();
  const navigate = useNavigate();
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    async function fetchStats() {
      if (!user?.userId) { setLoading(false); return; }
      try {
        const data = await getUserRank(user.userId);
        setStats(data);
      } catch (err) {
        setError('Could not load your stats.');
      } finally {
        setLoading(false);
      }
    }
    fetchStats();
  }, [user]);

  const wins = Number(stats?.wins ?? 0);
  const total = Number(stats?.totalMatches ?? 0);
  const losses = total - wins;
  const rating = stats?.rating != null ? Number(stats.rating).toFixed(0) : '—';
  const winRate = total > 0 ? `${((wins / total) * 100).toFixed(1)}%` : '—';

  return (
    <div className="profile-root">
      <div className="profile-glow-orb" />

      <div className="profile-container">
        {/* Header Card */}
        <div className="profile-hero glass">
          <div className="profile-avatar-wrap">
            <div className="profile-avatar">
              {user?.username?.charAt(0)?.toUpperCase() || '?'}
            </div>
            <div className="profile-avatar-ring" />
          </div>
          <div className="profile-hero-info">
            <h1 className="profile-username">{user?.username || '—'}</h1>
            <p className="profile-email">{user?.email || '—'}</p>
            {!loading && stats && (
              <span className="profile-rating-pill">⚡ {rating} ELO</span>
            )}
          </div>
        </div>

        {loading && (
          <div className="profile-loading">
            <span className="profile-spinner" />
            <p>Loading stats…</p>
          </div>
        )}

        {error && <div className="profile-error"><p>{error}</p></div>}

        {!loading && !error && (
          <>
            {/* Quick actions */}
            <div className="profile-actions">
              <button className="btn btn-primary" onClick={() => {
                startMatch();
                navigate('/queue');
              }}>
                Find Match
              </button>
              <button className="btn btn-ghost" onClick={() => navigate('/leaderboard')}>
                Leaderboard
              </button>
            </div>

            {/* Stats Grid */}
            <div className="profile-stats-grid">
              <div className="profile-stat-card">
                <span className="profile-stat-icon">🏆</span>
                <span className="profile-stat-value">{wins}</span>
                <span className="profile-stat-label">Wins</span>
              </div>
              <div className="profile-stat-card">
                <span className="profile-stat-icon">📉</span>
                <span className="profile-stat-value">{losses}</span>
                <span className="profile-stat-label">Losses</span>
              </div>
              <div className="profile-stat-card">
                <span className="profile-stat-icon">⚔</span>
                <span className="profile-stat-value">{total}</span>
                <span className="profile-stat-label">Total Matches</span>
              </div>
              <div className="profile-stat-card profile-stat-highlight">
                <span className="profile-stat-icon">📈</span>
                <span className="profile-stat-value">{winRate}</span>
                <span className="profile-stat-label">Win Rate</span>
              </div>
            </div>

            {/* Win Rate Bar */}
            {total > 0 && (
              <div className="profile-wr-section">
                <div className="profile-wr-header">
                  <span>Win Rate</span>
                  <span>{winRate}</span>
                </div>
                <div className="profile-wr-bar">
                  <div
                    className="profile-wr-fill"
                    style={{ '--scale': wins / total }}
                  />
                </div>
              </div>
            )}

            {total === 0 && (
              <div className="profile-no-matches">
                <span>⚔</span>
                <p>No matches played yet. Enter the arena!</p>
              </div>
            )}
          </>
        )}

        {/* Logout */}
        <button id="btn-logout" className="profile-logout" onClick={logout}>
          Sign Out
        </button>
      </div>
    </div>
  );
}

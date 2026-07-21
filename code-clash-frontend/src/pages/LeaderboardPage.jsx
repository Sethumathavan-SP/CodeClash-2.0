import { useEffect, useState } from 'react';
import { useAuth } from '../context/AuthContext';
import { getTopPlayers } from '../api/leaderboardApi';

const MEDAL = ['🥇', '🥈', '🥉'];
import './LeaderboardPage.css';

export function LeaderboardPage() {
  const { user } = useAuth();
  const [players, setPlayers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    async function fetchLeaderboard() {
      try {
        const data = await getTopPlayers(50);
        // data may be an array of { user: {username}, wins, totalMatches, rating }
        setPlayers(Array.isArray(data) ? data : []);
      } catch (err) {
        setError('Failed to load leaderboard data.');
      } finally {
        setLoading(false);
      }
    }
    fetchLeaderboard();
  }, []);

  return (
    <div className="lb-root">
      <div className="lb-glow-orb lb-glow-1" />
      <div className="lb-glow-orb lb-glow-2" />

      <div className="lb-container">
        <div className="lb-header">
          <p className="lb-eyebrow">● GLOBAL RANKINGS</p>
          <h1 className="lb-title">Leaderboard</h1>
          <p className="lb-subtitle">The top coders ranked by Elo rating.</p>
        </div>

        {loading && (
          <div className="lb-loading">
            <span className="lb-spinner" />
            <p>Loading rankings…</p>
          </div>
        )}

        {error && (
          <div className="lb-error">
            <p>{error}</p>
          </div>
        )}

        {!loading && !error && players.length === 0 && (
          <div className="lb-empty">
            <p>No leaderboard data yet. Be the first to compete!</p>
          </div>
        )}

        {!loading && !error && players.length > 0 && (
          <div className="lb-table-wrap glass">
            <table className="lb-table">
              <thead>
                <tr>
                  <th>Rank</th>
                  <th>Player</th>
                  <th>Rating</th>
                  <th>Wins</th>
                  <th>Matches</th>
                  <th>Win Rate</th>
                </tr>
              </thead>
              <tbody>
                {players.map((entry, i) => {
                  const username = entry?.username || `Player ${i+1}`;
                  const wins = Number(entry?.wins ?? 0);
                  const total = Number(entry?.totalMatches ?? 0);
                  const rating = entry?.rating != null ? Number(entry.rating).toFixed(0) : '—';
                  const winRate = total > 0 ? `${((wins / total) * 100).toFixed(0)}%` : '—';
                  const isMe = user?.username === username;
                  const rank = Number(entry?.rank ?? i + 1);
                  const top = rank <= 3 ? rank : 0;

                  return (
                    <tr
                      key={entry?.userId || i}
                      style={{ '--i': i }}
                      className={`lb-row ${isMe ? 'lb-row-me' : ''} ${top ? `lb-row-top-${top}` : ''}`}
                    >
                      <td className="lb-cell-rank">
                        {top ? (
                          <span className="lb-medal">{MEDAL[top - 1]}</span>
                        ) : (
                          <span className="lb-rank-num">#{rank}</span>
                        )}
                      </td>
                      <td className="lb-cell-player">
                        <span className="lb-avatar">
                          {username.charAt(0).toUpperCase()}
                        </span>
                        <span className="lb-username">
                          {username}
                          {isMe && <span className="lb-you-badge">You</span>}
                        </span>
                      </td>
                      <td className="lb-cell-rating">
                        <span className="lb-rating">{rating}</span>
                      </td>
                      <td className="lb-cell-wins">{wins}</td>
                      <td className="lb-cell-matches">{total}</td>
                      <td className="lb-cell-winrate">
                        <div className="lb-winrate-bar-wrap">
                          <span>{winRate}</span>
                          {total > 0 && (
                            <div className="lb-winrate-bar">
                              <div
                                className="lb-winrate-fill"
                                style={{ '--scale': wins / total }}
                              />
                            </div>
                          )}
                        </div>
                      </td>
                    </tr>
                  );
                })}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}

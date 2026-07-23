import api from './client';

// GET /leaderboard/top?limit=10 -> LeaderboardEntry[] { rank, username, wins, totalMatches, rating }
export async function getTopPlayers(limit = 50) {
  const response = await api.get('/leaderboard/top', {
    params: { limit },
  });
  return response.data;
}

// GET /leaderboard/user/{userId} -> LeaderboardEntry | null
export async function getUserRank(userId) {
  const response = await api.get(`/leaderboard/user/${userId}`);
  return response.data;
}
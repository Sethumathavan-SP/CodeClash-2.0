import axios from 'axios';

const BASE_URL = import.meta.env.VITE_API_BASE_URL;

function getAuthHeaders() {
  const token = localStorage.getItem('cc_token');
  return { Authorization: `Bearer ${token}`, 'Content-Type': 'application/json' };
}

// GET /leaderboard/top?limit=10 -> LeaderboardEntry[] { rank, username, wins, totalMatches, rating }
export async function getTopPlayers(limit = 50) {
  const response = await axios.get(`${BASE_URL}/leaderboard/top`, {
    headers: getAuthHeaders(),
    params: { limit },
  });
  return response.data;
}

// GET /leaderboard/user/{userId} -> LeaderboardEntry | null
export async function getUserRank(userId) {
  const response = await axios.get(`${BASE_URL}/leaderboard/user/${userId}`, {
    headers: getAuthHeaders(),
  });
  return response.data;
}

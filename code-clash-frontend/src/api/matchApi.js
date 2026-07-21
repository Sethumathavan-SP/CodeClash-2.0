import axios from 'axios';

const BASE_URL = import.meta.env.VITE_API_BASE_URL;

function getAuthHeaders() {
  const token = localStorage.getItem('cc_token');
  return { Authorization: `Bearer ${token}`, 'Content-Type': 'application/json' };
}

// POST /match/submit  ->  SubmissionInput { code, language, matchId, sender_id }
// Returns SubmissionResponse { status, message, failedTests:[{input,expectedOutput,actualOutput}] }
export async function submitCode(code, language, matchId, senderId, SubmissionTime) {
  const response = await axios.post(
    `${BASE_URL}/match/submit`,
    { code, language, matchId, senderId: senderId, SubmissionTime },
    { headers: getAuthHeaders() },
  );
  return response.data;
}

// GET /match/{id} -> MatchResultResponse { matchId, winnerUsername, status, message }
// Used when the arena timer expires to resolve the winner by the backend's score.
export async function getMatchResult(matchId) {
  const response = await axios.get(
    `${BASE_URL}/match/${matchId}`,
    { headers: getAuthHeaders() },
  );
  return response.data;
}

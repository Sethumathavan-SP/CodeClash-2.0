import api from './client';

// POST /match/submit  ->  SubmissionInput { code, language, matchId, senderId, SubmissionTime }
// Returns SubmissionResponse { status, message, failedTests:[{input,expectedOutput,actualOutput}] }
export async function submitCode(code, language, matchId, senderId, SubmissionTime) {
  const response = await api.post(
    '/match/submit',
    { code, language, matchId, senderId, SubmissionTime },
  );
  return response.data;
}

// GET /match/{id} -> MatchResultResponse { matchId, winnerUsername, status, message }
// Used when the arena timer expires to resolve the winner by the backend's score.
export async function getMatchResult(matchId) {
  const response = await api.get(`/match/${matchId}`);
  return response.data;
}

// GET /api/time -> { serverTime: epochMs }
// Used to sync client timer with server time.
export async function getServerTime() {
  const response = await api.get('/api/time');
  return response.data.serverTime;
}
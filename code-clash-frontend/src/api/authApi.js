import api from './client';

// SignUpResponse has no userId; log in immediately after so we get the id the
// arena needs for the submission's sender_id.
export async function signupUser(email, username, password) {
  await api.post('/auth/signup', { email, userName: username, password });
  return loginUser(username, password);
}

export async function loginUser(username, password) {
  const response = await api.post('/auth/login', { userName: username, password });
  return response.data; // { token, userName, email, userId }
}
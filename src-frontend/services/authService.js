import axiosClient from '../api/axiosClient';

const TOKEN_KEY = 'amazecare_token';
const USER_KEY = 'amazecare_user';


export async function login(username, password) {
  const { data } = await axiosClient.post('/auth/login', { username, password });
  localStorage.setItem(TOKEN_KEY, data.token);
  localStorage.setItem(USER_KEY, JSON.stringify({ username: data.username, role: data.role }));
  return data;
}


export async function registerUser({ username, password, roles }) {
  const { data } = await axiosClient.post('/auth/register/new', { username, password, roles });
  return data;
}

export function logout() {
  localStorage.removeItem(TOKEN_KEY);
  localStorage.removeItem(USER_KEY);
}

export function getStoredUser() {
  const raw = localStorage.getItem(USER_KEY);
  if (!raw) return null;
  try {
    return JSON.parse(raw);
  } catch {
    return null;
  }
}

export function getToken() {
  return localStorage.getItem(TOKEN_KEY);
}

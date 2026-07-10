import React, { createContext, useContext, useState, useCallback } from 'react';
import { login as loginRequest, logout as logoutStorage, getStoredUser, getToken } from '../services/authService';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(getStoredUser());
  const [token, setToken] = useState(getToken());

  const login = useCallback(async (username, password) => {
    const data = await loginRequest(username, password);
    setUser({ username: data.username, role: data.role });
    setToken(data.token);
    return data;
  }, []);

  const logout = useCallback(() => {
    logoutStorage();
    setUser(null);
    setToken(null);
  }, []);

  const value = {
    user,
    token,
    role: user?.role || null,
    isAuthenticated: Boolean(token && user),
    login,
    logout,
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used within an AuthProvider');
  return ctx;
}

import React from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Unauthorized() {
  const { logout } = useAuth();
  return (
    <div style={{ minHeight: '100vh', display: 'flex', alignItems: 'center', justifyContent: 'center', flexDirection: 'column', gap: 14 }}>
      <h1>Access restricted</h1>
      <p style={{ color: 'var(--color-ink-soft)' }}>Your account role doesn't have access to that page.</p>
      <div style={{ display: 'flex', gap: 10 }}>
        <Link className="btn btn-outline" to="/login">Back to login</Link>
        <button className="btn btn-primary" onClick={logout}>Log out</button>
      </div>
    </div>
  );
}

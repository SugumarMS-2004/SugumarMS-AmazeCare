import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { extractErrorMessage } from '../api/axiosClient';

const ROLE_HOME = {
  ADMIN: '/admin',
  DOCTOR: '/doctor',
  PATIENT: '/patient',
};

export default function LoginPage() {
  const { login } = useAuth();
  const navigate = useNavigate();

  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();
    setError('');

    if (!username.trim() || !password) {
      setError('Enter both username and password to continue.');
      return;
    }

    setSubmitting(true);
    try {
      const data = await login(username.trim(), password);

      const primaryRole = (data.role || '').split(',')[0].trim().toUpperCase();
      const destination = ROLE_HOME[primaryRole] || '/unauthorized';
      navigate(destination, { replace: true });
    } catch (err) {
      setError(extractErrorMessage(err) || 'Invalid username or password.');
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <div className="login-shell">
      <div className="login-hero">
        <div className="brand-mark">AmazeCare</div>
        <div>
          <h1>One login, three ways to care for people.</h1>
          <p>
            Admins keep the hospital running, doctors manage consultations and
            prescriptions, and patients book appointments and track their
            medical history — all from a single, role-aware sign-in.
          </p>
        </div>
        <div className="roles-row">
          <span className="role-chip">Admin dashboard</span>
          <span className="role-chip">Doctor dashboard</span>
          <span className="role-chip">Patient dashboard</span>
        </div>
      </div>

      <div className="login-form-side">
        <form className="login-card" onSubmit={handleSubmit}>
          <h2>Welcome back</h2>
          <p className="sub">Sign in with the credentials issued to your role.</p>

          {error && <div className="alert alert-error">{error}</div>}

          <div className="field">
            <label htmlFor="username">Username</label>
            <input
              id="username"
              type="text"
              autoComplete="username"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              placeholder="you@amazecare.com"
            />
          </div>

          <div className="field">
            <label htmlFor="password">Password</label>
            <input
              id="password"
              type="password"
              autoComplete="current-password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              placeholder="••••••••"
            />
          </div>

          <button className="btn btn-primary" type="submit" disabled={submitting}>
            {submitting ? 'Signing in…' : 'Sign in'}
          </button>

          <p className="sub" style={{ marginTop: 14, textAlign: 'center' }}>
            New patient? <Link to="/signup">Create an account</Link>
          </p>
        </form>
      </div>
    </div>
  );
}

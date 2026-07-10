import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import patientService from '../services/patientService';
import { registerUser } from '../services/authService';
import { extractErrorMessage } from '../api/axiosClient';

const emptyForm = {
  fullName: '', email: '', mobileNumber: '', dateOfBirth: '', gender: '', password: '',
};

export default function PatientSignup() {
  const navigate = useNavigate();
  const [form, setForm] = useState(emptyForm);
  const [error, setError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();
    setError('');
    setSubmitting(true);
    try {

      await patientService.signUp({
        fullName: form.fullName,
        email: form.email,
        mobileNumber: form.mobileNumber,
        dateOfBirth: form.dateOfBirth,
        gender: form.gender,
        password: form.password,
      });

      await registerUser({ username: form.email, password: form.password, roles: 'PATIENT' });

      navigate('/login', { replace: true, state: { justRegistered: true } });
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <div className="login-shell">
      <div className="login-hero">
        <div className="brand-mark">AmazeCare</div>
        <div>
          <h1>Your care, organized in one place.</h1>
          <p>Create a patient account to book appointments, message your care team, and keep every visit on record.</p>
        </div>
      </div>
      <div className="login-form-side">
        <form className="login-card" style={{ maxWidth: 460 }} onSubmit={handleSubmit}>
          <h2>Create your account</h2>
          <p className="sub">Takes about a minute.</p>

          {error && <div className="alert alert-error">{error}</div>}

          <div className="form-grid">
            <div className="field">
              <label>Full name</label>
              <input value={form.fullName} onChange={(e) => setForm({ ...form, fullName: e.target.value })} required />
            </div>
            <div className="field">
              <label>Email (also your login username)</label>
              <input type="email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} required />
            </div>
            <div className="field">
              <label>Mobile number</label>
              <input value={form.mobileNumber} onChange={(e) => setForm({ ...form, mobileNumber: e.target.value })} placeholder="10 digits" required />
            </div>
            <div className="field">
              <label>Date of birth</label>
              <input type="date" value={form.dateOfBirth} onChange={(e) => setForm({ ...form, dateOfBirth: e.target.value })} required />
            </div>
            <div className="field">
              <label>Gender</label>
              <select value={form.gender} onChange={(e) => setForm({ ...form, gender: e.target.value })} required>
                <option value="">Select</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
              </select>
            </div>
            <div className="field">
              <label>Password</label>
              <input type="password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} required />
            </div>
          </div>

          <button className="btn btn-primary" type="submit" disabled={submitting} style={{ width: '100%', justifyContent: 'center', marginTop: 18 }}>
            {submitting ? 'Creating account…' : 'Create account'}
          </button>

          <p className="sub" style={{ marginTop: 14 }}>
            Already have an account? <Link to="/login">Sign in</Link>
          </p>
        </form>
      </div>
    </div>
  );
}

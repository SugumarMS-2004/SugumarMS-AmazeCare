import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import patientService from '../../services/patientService';
import appointmentService from '../../services/appointmentService';
import { extractErrorMessage } from '../../api/axiosClient';

export default function PatientHome() {
  const [profile, setProfile] = useState(null);
  const [stats, setStats] = useState({ upcoming: null, completed: null });
  const [error, setError] = useState('');

  useEffect(() => {
    let cancelled = false;

    async function load() {
      try {
        const me = await patientService.getMyProfile();
        if (cancelled) return;
        setProfile(me);

        const appts = await appointmentService.getByPatient(me.patientId);
        if (cancelled) return;
        const upcoming = appts.filter((a) => ['Scheduled', 'Accepted'].includes(a.status)).length;
        const completed = appts.filter((a) => a.status === 'Completed').length;
        setStats({ upcoming, completed });
      } catch (err) {
        if (!cancelled) setError(extractErrorMessage(err));
      }
    }

    load();
    return () => { cancelled = true; };
  }, []);

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Overview</div>
          <h2>{profile ? `Welcome, ${profile.fullName}` : 'Patient dashboard'}</h2>
        </div>
      </div>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="stat-grid">
        <div className="stat-tile">
          <div className="stat-value">{stats.upcoming ?? '—'}</div>
          <div className="stat-label">Upcoming appointments</div>
        </div>
        <div className="stat-tile">
          <div className="stat-value">{stats.completed ?? '—'}</div>
          <div className="stat-label">Completed visits</div>
        </div>
      </div>

      <div className="card">
        <h3>Quick actions</h3>
        <div style={{ display: 'flex', gap: 10, flexWrap: 'wrap', marginTop: 12 }}>
          <Link className="btn btn-primary" to="/patient/book">Book an appointment</Link>
          <Link className="btn btn-primary" to="/patient/appointments">My appointments</Link>
          
        </div>
      </div>
    </div>
  );
}

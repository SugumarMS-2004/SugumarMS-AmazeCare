import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import doctorService from '../../services/doctorService';
import patientService from '../../services/patientService';
import appointmentService from '../../services/appointmentService';
import medicineService from '../../services/medicineService';
import { extractErrorMessage } from '../../api/axiosClient';

export default function AdminHome() {
  const [counts, setCounts] = useState({ doctors: null, patients: null, appointments: null, medicines: null });
  const [error, setError] = useState('');

  useEffect(() => {
    let cancelled = false;

    async function loadCounts() {
      try {
        const [doctors, patients, appointments, medicines] = await Promise.all([
          doctorService.getAllDoctorsAdmin(),
          patientService.getAllPatientsAdmin(),
          appointmentService.getAllAdmin(),
          medicineService.getAllActive(),
        ]);
        if (cancelled) return;
        setCounts({
          doctors: doctors.length,
          patients: patients.length,
          appointments: appointments.length,
          medicines: medicines.length,
        });
      } catch (err) {
        if (!cancelled) setError(extractErrorMessage(err));
      }
    }

    loadCounts();
    return () => { cancelled = true; };
  }, []);

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Overview</div>
          <h2>Admin dashboard</h2>
        </div>
      </div>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="stat-grid">
        <div className="stat-tile">
          <div className="stat-value">{counts.doctors ?? '—'}</div>
          <div className="stat-label">Doctors on staff</div>
        </div>
        <div className="stat-tile">
          <div className="stat-value">{counts.patients ?? '—'}</div>
          <div className="stat-label">Registered patients</div>
        </div>
        <div className="stat-tile">
          <div className="stat-value">{counts.appointments ?? '—'}</div>
          <div className="stat-label">Total appointments</div>
        </div>
        <div className="stat-tile">
          <div className="stat-value">{counts.medicines ?? '—'}</div>
          <div className="stat-label">Active medicines</div>
        </div>
      </div>

      <div className="card">
        <h3>Quick actions</h3>
        <div style={{ display: 'flex', gap: 10, flexWrap: 'wrap', marginTop: 12 }}>
          <Link className="btn btn-primary" to="/admin/doctors">Manage doctors</Link>
          <Link className="btn btn-primary" to="/admin/patients">Manage patients</Link>
          <Link className="btn btn-primary" to="/admin/appointments">Manage appointments</Link>
          <Link className="btn btn-primary" to="/admin/medicines">Manage medicines</Link>
        </div>
      </div>
    </div>
  );
}

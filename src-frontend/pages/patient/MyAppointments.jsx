import React, { useEffect, useState, useCallback } from 'react';
import DataTable from '../../components/DataTable';
import StatusBadge from '../../components/StatusBadge';
import patientService from '../../services/patientService';
import appointmentService from '../../services/appointmentService';
import { extractErrorMessage } from '../../api/axiosClient';

export default function MyAppointments() {
  const [appointments, setAppointments] = useState([]);

  const [filteredAppointments, setFilteredAppointments] = useState([]);
  const [searchStatus, setSearchStatus] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  const load = useCallback(async () => {
    setLoading(true);
    setError('');
    try {
      const me = await patientService.getMyProfile();
      const data = await appointmentService.getByPatient(me.patientId);

      data.sort((a, b) => (b.appointmentDate || '').localeCompare(a.appointmentDate || ''));
      setAppointments(data);
      setFilteredAppointments(data);
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => { load(); }, [load]);

  function handleSearch(e) {
    e.preventDefault();

    if (!searchStatus.trim()) {
      setFilteredAppointments(appointments);
      return;
    }

    const filtered = appointments.filter((appointment) =>
      appointment.status
        ?.toLowerCase()
        .includes(searchStatus.toLowerCase())
    );

    setFilteredAppointments(filtered);
  }

  const columns = [
    { key: 'appointmentId', label: 'ID' },
    // { key: 'doctor', label: 'Doctor', render: (r) => (r.doctor ? `Dr. ${r.doctor.fullName} (${r.doctor.specialty})` : '—') },
    { key: 'appointmentDate', label: 'Date', render: (r) => r.appointmentDate?.replace('T', ' ') },
    { key: 'visitType', label: 'Visit type' },
    { key: 'symptomsDescription', label: 'Symptoms' },
    { key: 'status', label: 'Status', render: (r) => <StatusBadge status={r.status} /> },
  ];

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Patient</div>
          <h2>My appointments</h2>
        </div>
      </div>

      <form
        onSubmit={handleSearch}
        className="card"
        style={{
          display: "flex",
          gap: "10px",
          alignItems: "flex-end",
          marginBottom: "15px",
        }}
      >
        <div className="field" style={{ flex: 1 }}>
          <label>Search Status</label>

          <input
            value={searchStatus}
            onChange={(e) => setSearchStatus(e.target.value)}
            placeholder="Scheduled, Approved, Completed..."
          />
        </div>

        <button className="btn btn-outline" type="submit">
          Search
        </button>

        <button
          type="button"
          className="btn btn-primary"
          onClick={() => {
            setSearchStatus('');
            setFilteredAppointments(appointments);
          }}
        >
          Reset
        </button>
      </form>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="card">
        {loading ? (
          <div className="empty-state">Loading appointments…</div>
        ) : (
          <DataTable
            columns={columns}
            rows={filteredAppointments}
            keyField="appointmentId"
            emptyMessage="You haven't booked any appointments yet."
          />
        )}
      </div>

      <p style={{ color: 'var(--color-ink-soft)', fontSize: 13 }}>
        Need to reschedule or cancel? Please contact the front desk — patient self-service
        rescheduling isn't wired up on the backend yet.
      </p>
    </div>
  );
}

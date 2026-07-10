import React, { useEffect, useState, useCallback } from 'react';
import { Link } from 'react-router-dom';
import DataTable from '../../components/DataTable';
import StatusBadge from '../../components/StatusBadge';
import doctorService from '../../services/doctorService';
import appointmentService from '../../services/appointmentService';
import { extractErrorMessage } from '../../api/axiosClient';
import { useToast } from '../../context/ToastContext';

export default function MyAppointments() {
  const toast = useToast();
  const [doctorId, setDoctorId] = useState(null);
  const [filteredAppointments, setFilteredAppointments] = useState([]);
  const [searchStatus, setSearchStatus] = useState('');
  const [appointments, setAppointments] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [updatingId, setUpdatingId] = useState(null);

  const load = useCallback(async () => {
    setLoading(true);
    setError('');
    try {
      const me = await doctorService.getMyProfile();
      setDoctorId(me.doctorId);
      const data = await appointmentService.getByDoctor(me.doctorId);
      // Most recent first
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

  async function updateStatus(appt, status) {

    console.log("Appointment object:", appt);
    console.log("Appointment ID:", appt?.appointmentId);



    setUpdatingId(appt.appointmentId);
    try {
      await appointmentService.updateStatus(appt.appointmentId, status);
      toast.success(`Appointment marked ${status.toLowerCase()}.`);
      await load();
    } catch (err) {
      toast.error(extractErrorMessage(err));
    } finally {
      setUpdatingId(null);
    }
  }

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
    // { key: 'patient', label: 'Patient', render: (r) => r.patient?.fullName || `#${r.patient?.patientId ?? '—'}` },
    // { key: 'contact', label: 'Contact', render: (r) => r.patient?.mobileNumber || '—' },
    { key: 'appointmentDate', label: 'Date', render: (r) => r.appointmentDate?.replace('T', ' ') },
    { key: 'symptomsDescription', label: 'Symptoms' },
    { key: 'status', label: 'Status', render: (r) => <StatusBadge status={r.status} /> },
  ];

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Doctor</div>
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
          <label>Search by Status</label>

          <input
            value={searchStatus}
            onChange={(e) => setSearchStatus(e.target.value)}
            placeholder="Scheduled, Accepted, Rejected..."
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
            emptyMessage="No appointments assigned to you yet."
            actions={(row) => {
              const busy = updatingId === row.appointmentId;
              if (row.status === 'Scheduled') {
                return (
                  <>
                    <button className="btn btn-primary btn-sm" disabled={busy} onClick={() => updateStatus(row, 'Accepted')}>Accept</button>
                    <button className="btn btn-danger btn-sm" disabled={busy} onClick={() => updateStatus(row, 'Rejected')}>Reject</button>
                  </>
                );
              }
              if (row.status === 'Accepted') {
                return (
                  <>
                    <Link className="btn btn-outline btn-sm" to={`/doctor/consultation/${row.appointmentId}`} state={{ appointment: row }}>Start consultation</Link>
                    <button className="btn btn-primary btn-sm" disabled={busy} onClick={() => updateStatus(row, 'Completed')}>Mark completed</button>
                  </>
                );
              }
              if (row.status === 'Completed') {
                return <Link className="btn btn-outline btn-sm" to={`/doctor/consultation/${row.appointmentId}`} state={{ appointment: row }}>View consultation</Link>;
              }
              return null;
            }}
          />
        )}
      </div>
    </div>
  );
}

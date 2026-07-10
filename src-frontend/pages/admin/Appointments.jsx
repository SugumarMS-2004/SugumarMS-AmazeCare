import React, { useEffect, useState } from 'react';
import DataTable from '../../components/DataTable';
import Modal from '../../components/Modal';
import StatusBadge from '../../components/StatusBadge';
import appointmentService from '../../services/appointmentService';
import doctorService from '../../services/doctorService';
import patientService from '../../services/patientService';
import { extractErrorMessage } from '../../api/axiosClient';
import { useToast } from '../../context/ToastContext';

const emptyForm = {
  appointmentId: 1,
  patientId: '',
  doctorId: '',
  appointmentDate: '',
  visitType: '',
  symptomsDescription: '',
  status: 'Scheduled',
};

function toIsoLocal(value) {
  return value ? `${value}:00` : null;
}

export default function Appointments() {
  const toast = useToast();
  const [appointments, setAppointments] = useState([]);
  const [filteredAppointments, setFilteredAppointments] = useState([]);
  const [searchStatus, setSearchStatus] = useState('');

  const [doctors, setDoctors] = useState([]);
  const [patients, setPatients] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  const [modalOpen, setModalOpen] = useState(false);
  const [form, setForm] = useState(emptyForm);
  const [isEditing, setIsEditing] = useState(false);
  const [saving, setSaving] = useState(false);
  const [formError, setFormError] = useState('');

  async function loadAll() {
    setLoading(true);
    setError('');
    try {
      const [appts, docs, pats] = await Promise.all([
        appointmentService.getAllAdmin(),
        doctorService.getAllDoctorsAdmin(),
        patientService.getAllPatientsAdmin(),
      ]);
      setAppointments(appts);
      setFilteredAppointments(appts);
      setDoctors(docs);
      setPatients(pats);
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { loadAll(); }, []);

  function openAdd() {
    setForm(emptyForm);
    setIsEditing(false);
    setFormError('');
    setModalOpen(true);
  }

  function openEdit(appt) {
    setForm({
      appointmentId: appt.appointmentId,
      patientId: appt.patient?.patientId ?? appt.patientId ?? '',
      doctorId: appt.doctor?.doctorId ?? appt.doctorId ?? '',
      appointmentDate: appt.appointmentDate ? appt.appointmentDate.slice(0, 16) : '',
      visitType: appt.visitType || '',
      symptomsDescription: appt.symptomsDescription || '',
      status: appt.status || 'Scheduled',
    });
    setIsEditing(true);
    setFormError('');
    setModalOpen(true);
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

  async function handleSubmit(e) {
    e.preventDefault();
    setFormError('');

    // --- PAST DATE VALIDATION ---
    const selectedDate = new Date(form.appointmentDate);
    const currentDate = new Date();

    if (selectedDate < currentDate) {
      setFormError("Appointment date and time cannot be in the past.");
      return;
    }
    // ----------------------------

    setSaving(true);
    try {
      const payload = {
        ...form,
        patientId: Number(form.patientId),
        doctorId: Number(form.doctorId),
        appointmentDate: toIsoLocal(form.appointmentDate),
      };
      if (isEditing) {
        await appointmentService.updateAdmin(payload);
        toast.success('Appointment updated.');
      } else {
        await appointmentService.addAdmin(payload);
        toast.success('Appointment created.');
      }
      setModalOpen(false);
      await loadAll();
    } catch (err) {
      setFormError(extractErrorMessage(err));
    } finally {
      setSaving(false);
    }
  }

  async function handleDelete(appointmentId) {
    const confirmed = window.confirm(
      "Are you sure you want to delete this appointment?"
    );

    if (!confirmed) return;

    try {
      const message = await appointmentService.deleteAppointment(appointmentId);

      toast.success(message || "Appointment deleted successfully.");

      await loadAll();
    } catch (err) {
      toast.error(extractErrorMessage(err));
    }
  }

  const getPatientName = (row) => {
    if (row.patient?.fullName) return row.patient.fullName;
    const targetId = String(row.patientId || row.patient?.patientId || '');
    const matched = patients.find(p => String(p.patientId) === targetId);
    return matched ? matched.fullName : (targetId ? `#${targetId}` : '—');
  };

  const getDoctorName = (row) => {
    if (row.doctor?.fullName) return `Dr. ${row.doctor.fullName}`;
    const targetId = String(row.doctorId || row.doctor?.doctorId || '');
    const matched = doctors.find(d => String(d.doctorId) === targetId);
    return matched ? `Dr. ${matched.fullName}` : '—';
  };

  const columns = [
    { key: 'appointmentId', label: 'ID' },
    // { key: 'patient', label: 'Patient', render: (r) => getPatientName(r) },
    // { key: 'doctor', label: 'Doctor', render: (r) => getDoctorName(r) },
    { key: 'appointmentDate', label: 'Date', render: (r) => r.appointmentDate?.replace('T', ' ') },
    { key: 'visitType', label: 'Visit type' },
    { key: 'status', label: 'Status', render: (r) => <StatusBadge status={r.status} /> },
  ];

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Admin</div>
          <h2>Manage appointments</h2>
        </div>
        <button className="btn btn-accent" onClick={openAdd}>+ New appointment</button>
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
            emptyMessage="No appointments scheduled yet."
            actions={(row) => (
              <>
                <button
                  className="btn btn-outline btn-sm"
                  style={{
                    marginLeft: "8px",
                    backgroundColor: " #0E6E63",
                    border: "1px solid  #0E6E63",
                    color: "#ffffff",
                  }}
                  onClick={() => openEdit(row)}
                >
                  Edit
                </button>

                <button
                  className="btn btn-outline btn-sm"
                  style={{
                    marginLeft: "8px",
                    backgroundColor: " #0E6E63",
                    border: "1px solid  #0E6E63",
                    color: "#ffffff",
                  }}
                  onClick={() => handleDelete(row.appointmentId)}
                >
                  Delete
                </button>
              </>
            )}
          />
        )}
      </div>

      {modalOpen && (
        <Modal title={isEditing ? 'Edit appointment' : 'New appointment'} onClose={() => setModalOpen(false)}>
          <form onSubmit={handleSubmit}>
            {formError && <div className="alert alert-error">{formError}</div>}
            <div className="form-grid">
              <div className="field">
                <label>Patient</label>
                <select value={form.patientId} onChange={(e) => setForm({ ...form, patientId: e.target.value })} required>
                  <option value="">Select patient</option>
                  {patients.map((p) => (
                    <option key={p.patientId} value={p.patientId}>{p.fullName} (#{p.patientId})</option>
                  ))}
                </select>
              </div>
              <div className="field">
                <label>Doctor</label>
                <select value={form.doctorId} onChange={(e) => setForm({ ...form, doctorId: e.target.value })} required>
                  <option value="">Select doctor</option>
                  {doctors.map((d) => (
                    <option key={d.doctorId} value={d.doctorId}>Dr. {d.fullName} — {d.specialty}</option>
                  ))}
                </select>
              </div>
              <div className="field">
                <label>Date &amp; time</label>
                <input
                  type="datetime-local"
                  value={form.appointmentDate}
                  onChange={(e) => setForm({ ...form, appointmentDate: e.target.value })}
                  required
                />
              </div>
              <div className="field">
                <label>Visit type</label>
                <select value={form.visitType} onChange={(e) => setForm({ ...form, visitType: e.target.value })} required>
                  <option value="">Select</option>
                  <option value="General Checkup">General Checkup</option>
                  <option value="Follow Up">Follow Up</option>
                  <option value="Specific Issue">Specific Issue</option>
                  <option value="Emergency">Emergency</option>
                </select>
              </div>
              <div className="field" style={{ gridColumn: '1 / -1' }}>
                <label>Symptoms / notes</label>
                <textarea value={form.symptomsDescription} onChange={(e) => setForm({ ...form, symptomsDescription: e.target.value })} required />
              </div>
              <div className="field">
                <label>Status</label>
                <select value={form.status} onChange={(e) => setForm({ ...form, status: e.target.value })} required>
                  <option value="Scheduled">Scheduled</option>
                  <option value="Accepted">Accepted</option>
                  <option value="Rejected">Rejected</option>
                  <option value="Completed">Completed</option>
                  <option value="Cancelled">Cancelled</option>
                </select>
              </div>
            </div>
            <div className="modal-actions">
              <button type="button" className="btn btn-outline" onClick={() => setModalOpen(false)}>Cancel</button>
              <button type="submit" className="btn btn-primary" disabled={saving}>{saving ? 'Saving…' : 'Save appointment'}</button>
            </div>
          </form>
        </Modal>
      )}
    </div>
  );
}
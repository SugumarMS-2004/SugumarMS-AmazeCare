import React, { useEffect, useState } from 'react';
import DataTable from '../../components/DataTable';
import Modal from '../../components/Modal';
import doctorService from '../../services/doctorService';
import patientService from '../../services/patientService';
import appointmentService from '../../services/appointmentService';
import { extractErrorMessage } from '../../api/axiosClient';
import { useToast } from '../../context/ToastContext';

function toIsoLocal(value) {
  return value ? `${value}:00` : null;
}

export default function BookAppointment() {
  const toast = useToast();
  const [doctors, setDoctors] = useState([]);
  const [specialty, setSpecialty] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  const [selectedDoctor, setSelectedDoctor] = useState(null);
  const [form, setForm] = useState({ appointmentDate: '', visitType: '', symptomsDescription: '' });
  const [saving, setSaving] = useState(false);
  const [formError, setFormError] = useState('');

  async function loadDoctors(spec) {
    setLoading(true);
    setError('');
    try {
      const data = spec
        ? await doctorService.getDoctorsBySpecialty(spec)
        : await doctorService.getAllActiveDoctors();
      setDoctors(data);
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { loadDoctors(''); }, []);

  function handleSearch(e) {
    e.preventDefault();
    loadDoctors(specialty.trim());
  }

  function openBooking(doctor) {
    setSelectedDoctor(doctor);
    setForm({ appointmentDate: '', visitType: '', symptomsDescription: '' });
    setFormError('');
  }

  async function handleSchedule(e) {
    e.preventDefault();
    setFormError('');

    // Past Date Validation Check
    if (form.appointmentDate && new Date(form.appointmentDate) < new Date()) {
      setFormError("Don't enter past date");
      return;
    }

    setSaving(true);
    try {
      const me = await patientService.getMyProfile();
      await appointmentService.schedule({
        patientId: me.patientId,
        doctorId: selectedDoctor.doctorId,
        appointmentDate: toIsoLocal(form.appointmentDate),
        visitType: form.visitType,
        symptomsDescription: form.symptomsDescription,
        status: 'Scheduled',
      });
      toast.success(`Appointment requested with Dr. ${selectedDoctor.fullName}.`);
      setSelectedDoctor(null);
    } catch (err) {
      setFormError(extractErrorMessage(err));
    } finally {
      setSaving(false);
    }
  }

  const columns = [
    { key: 'fullName', label: 'Doctor', render: (r) => `Dr. ${r.fullName}` },
    { key: 'specialty', label: 'Specialty' },
    { key: 'qualification', label: 'Qualification' },
    { key: 'experienceYears', label: 'Experience', render: (r) => `${r.experienceYears} yrs` },
  ];

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Patient</div>
          <h2>Book an appointment</h2>
        </div>
      </div>

      <form onSubmit={handleSearch} className="card" style={{ display: 'flex', gap: 10, alignItems: 'flex-end' }}>
        <div className="field" style={{ flex: 1 }}>
          <label>Filter by specialty</label>
          <input value={specialty} onChange={(e) => setSpecialty(e.target.value)} placeholder="e.g. Cardiology (leave blank for all)" />
        </div>
        <button className="btn btn-outline" type="submit">Search</button>
      </form>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="card">
        {loading ? (
          <div className="empty-state">Loading doctors…</div>
        ) : (
          <DataTable
            columns={columns}
            rows={doctors}
            keyField="doctorId"
            emptyMessage="No doctors match that specialty."
            actions={(row) => <button className="btn btn-primary btn-sm" onClick={() => openBooking(row)}>Book</button>}
          />
        )}
      </div>

      {selectedDoctor && (
        <Modal title={`Book with Dr. ${selectedDoctor.fullName}`} onClose={() => setSelectedDoctor(null)}>
          <form onSubmit={handleSchedule}>
            {formError && <div className="alert alert-error">{formError}</div>}
            <div className="form-grid">
              <div className="field">
                <label>Date &amp; time</label>
                <input
                  type="datetime-local"
                  value={form.appointmentDate}
                  onChange={(e) => {
                    const selected = e.target.value;
                    setForm({ ...form, appointmentDate: selected });

                    // Live typing evaluation
                    if (selected && new Date(selected) < new Date()) {
                      setFormError("Don't enter past date");
                    } else {
                      setFormError("");
                    }
                  }}
                  required
                />
              </div>
              <div className="field">
                <label>Nature of visit</label>
                <select value={form.visitType} onChange={(e) => setForm({ ...form, visitType: e.target.value })} required>
                  <option value="">Select</option>
                  <option value="General Checkup">General Checkup</option>
                  <option value="Follow Up">Follow Up</option>
                  <option value="Specific Issue">Specific Issue</option>
                  <option value="Emergency">Emergency</option>
                </select>
              </div>
              <div className="field" style={{ gridColumn: '1 / -1' }}>
                <label>Symptoms / health concerns</label>
                <textarea value={form.symptomsDescription} onChange={(e) => setForm({ ...form, symptomsDescription: e.target.value })} required />
              </div>
            </div>
            <div className="modal-actions">
              <button type="button" className="btn btn-outline" onClick={() => setSelectedDoctor(null)}>Cancel</button>
              <button type="submit" className="btn btn-primary" disabled={saving}>{saving ? 'Booking…' : 'Confirm appointment'}</button>
            </div>
          </form>
        </Modal>
      )}
    </div>
  );
}
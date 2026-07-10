import React, { useEffect, useState } from 'react';
import DataTable from '../../components/DataTable';
import Modal from '../../components/Modal';
import patientService from '../../services/patientService';
import { extractErrorMessage } from '../../api/axiosClient';
import { useToast } from '../../context/ToastContext';

const emptyForm = {
  patientId: 1,
  fullName: '',
  email: '',
  mobileNumber: '',
  dateOfBirth: '',
  gender: '',
};

export default function Patients() {
  const toast = useToast();
  const [patients, setPatients] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [searchName, setSearchName] = useState('');
  const [modalOpen, setModalOpen] = useState(false);
  const [form, setForm] = useState(emptyForm);
  const [isEditing, setIsEditing] = useState(false);
  const [saving, setSaving] = useState(false);
  const [formError, setFormError] = useState('');

  async function loadPatients(fullName = '') {
    setLoading(true);
    setError('');

    try {
      const data = fullName
        ? await patientService.searchPatientsByName(fullName)
        : await patientService.getAllPatientsAdmin();

      setPatients(data);
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { loadPatients(); }, []);

  function openAdd() {
    setForm(emptyForm);
    setIsEditing(false);
    setFormError('');
    setModalOpen(true);
  }

  function openEdit(patient) {
    setForm({
      patientId: patient.patientId,
      fullName: patient.fullName || '',
      email: patient.email || '',
      mobileNumber: patient.mobileNumber || '',
      dateOfBirth: patient.dateOfBirth || '',
      gender: patient.gender || '',
    });
    setIsEditing(true);
    setFormError('');
    setModalOpen(true);
  }

  function handleSearch(e) {
    e.preventDefault();
    loadPatients(searchName.trim());
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setFormError('');
    setSaving(true);
    try {
      if (isEditing) {
        await patientService.updatePatientAdmin(form);
        toast.success('Patient details updated.');
      } else {
        await patientService.addPatientAdmin(form);
        toast.success('New patient added.');
      }
      setModalOpen(false);
      await loadPatients();
    } catch (err) {
      setFormError(extractErrorMessage(err));
    } finally {
      setSaving(false);
    }
  }

  async function handleDelete(patientId) {
    const confirmed = window.confirm(
      "Are you sure you want to delete this patient?"
    );

    if (!confirmed) return;

    try {
      const message = await patientService.deletePatientAdmin(patientId);

      toast.success(message || "Patient deleted successfully.");

      await loadPatients();
    } catch (err) {
      toast.error(extractErrorMessage(err));
    }
  }

  const columns = [
    { key: 'patientId', label: 'ID' },
    { key: 'fullName', label: 'Name' },
    { key: 'email', label: 'Email' },
    { key: 'mobileNumber', label: 'Mobile' },
    { key: 'dateOfBirth', label: 'Date of birth' },
    { key: 'gender', label: 'Gender' },
  ];

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Admin</div>
          <h2>Manage patients</h2>
        </div>
        <button className="btn btn-accent" onClick={openAdd}>+ Add patient</button>
      </div>

      <form
        onSubmit={handleSearch}
        className="card"
        style={{
          display: 'flex',
          gap: 10,
          alignItems: 'flex-end',
          marginBottom: 15,
        }}
      >
        <div className="field" style={{ flex: 1 }}>
          <label>Search Patient</label>

          <input
            value={searchName}
            onChange={(e) => setSearchName(e.target.value)}
            placeholder="Enter patient name"
          />
        </div>

        <button className="btn btn-outline" type="submit">
          Search
        </button>

        <button
          type="button"
          className="btn btn-primary"
          onClick={() => {
            setSearchName('');
            loadPatients();
          }}
        >
          Reset
        </button>
      </form>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="card">
        {loading ? (
          <div className="empty-state">Loading patients…</div>
        ) : (
          <DataTable
            columns={columns}
            rows={patients}
            keyField="patientId"
            emptyMessage="No patients registered yet."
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
                    color: "white",
                  }}
                  onClick={() => handleDelete(row.patientId)}
                >
                  Delete
                </button>
              </>
            )}
          />
        )}
      </div>

      {modalOpen && (
        <Modal title={isEditing ? 'Edit patient' : 'Add patient'} onClose={() => setModalOpen(false)}>
          <form onSubmit={handleSubmit}>
            {formError && <div className="alert alert-error">{formError}</div>}
            <div className="form-grid">
              <div className="field">
                <label>Full name</label>
                <input value={form.fullName} onChange={(e) => setForm({ ...form, fullName: e.target.value })} required />
              </div>
              <div className="field">
                <label>Email</label>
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
            </div>
            <div className="modal-actions">
              <button type="button" className="btn btn-outline" onClick={() => setModalOpen(false)}>Cancel</button>
              <button type="submit" className="btn btn-primary" disabled={saving}>{saving ? 'Saving…' : 'Save patient'}</button>
            </div>
          </form>
        </Modal>
      )}
    </div>
  );
}
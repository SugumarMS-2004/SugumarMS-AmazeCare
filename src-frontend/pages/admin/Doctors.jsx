import React, { useEffect, useState } from 'react';
import DataTable from '../../components/DataTable';
import Modal from '../../components/Modal';
import doctorService from '../../services/doctorService';
import { registerUser } from '../../services/authService';
import { extractErrorMessage } from '../../api/axiosClient';
import { useToast } from '../../context/ToastContext';

const emptyForm = {
  doctorId: 1,
  fullName: '',
  email: '',
  password: '',
  specialty: '',
  qualification: '',
  designation: '',
  experienceYears: '',
};

export default function Doctors() {
  const toast = useToast();

  const [doctors, setDoctors] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [loginDoctor, setLoginDoctor] = useState(null);
  const [loginPassword, setLoginPassword] = useState('');
  const [loginSaving, setLoginSaving] = useState(false);
  const [specialty, setSpecialty] = useState('');
  const [modalOpen, setModalOpen] = useState(false);
  const [form, setForm] = useState(emptyForm);
  const [isEditing, setIsEditing] = useState(false);
  const [saving, setSaving] = useState(false);
  const [formError, setFormError] = useState('');

  async function loadDoctors(spec = '') {
    setLoading(true);
    setError('');

    try {
      const data = spec
        ? await doctorService.getDoctorsBySpecialty(spec)
        : await doctorService.getAllDoctorsAdmin();

      setDoctors(data);
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }

  function handleSearch(e) {
    e.preventDefault();
    loadDoctors(specialty.trim());
  }

  useEffect(() => {
    loadDoctors();
  }, []);

  function openAdd() {
    setForm(emptyForm);
    setIsEditing(false);
    setFormError('');
    setModalOpen(true);
  }

  function openEdit(doctor) {
    setForm({
      doctorId: doctor.doctorId,
      fullName: doctor.fullName || '',
      email: doctor.email || '',
      password: '',
      specialty: doctor.specialty || '',
      qualification: doctor.qualification || '',
      designation: doctor.designation || '',
      experienceYears: doctor.experienceYears ?? '',
    });

    setIsEditing(true);
    setFormError('');
    setModalOpen(true);
  }

  async function handleSubmit(e) {
    e.preventDefault();

    setFormError('');
    setSaving(true);

    try {
      const payload = {
        ...form,
        experienceYears: Number(form.experienceYears) || 0,
      };

      if (isEditing && !payload.password) {
        delete payload.password;
      }

      if (isEditing) {
        await doctorService.updateDoctor(payload);
        toast.success('Doctor details updated.');
      } else {
        await doctorService.addDoctor(payload);
        toast.success('New doctor added.');
      }

      setModalOpen(false);
      await loadDoctors();
    } catch (err) {
      setFormError(extractErrorMessage(err));
    } finally {
      setSaving(false);
    }
  }

  async function handleDelete(doctorId) {
    const confirmed = window.confirm(
      'Are you sure you want to delete this doctor?'
    );

    if (!confirmed) return;

    try {
      const message = await doctorService.deleteDoctor(doctorId);

      toast.success(message || 'Doctor deleted successfully.');

      await loadDoctors();
    } catch (err) {
      toast.error(extractErrorMessage(err));
    }
  }

  async function handleCreateLogin(e) {
    e.preventDefault();

    if (!loginDoctor) return;

    setLoginSaving(true);

    try {
      await registerUser({
        username: loginDoctor.email,
        password: loginPassword,
        roles: "DOCTOR",
      });

      toast.success("Doctor login created successfully.");

      setLoginDoctor(null);
      setLoginPassword("");

    } catch (err) {
      toast.error(extractErrorMessage(err));
    } finally {
      setLoginSaving(false);
    }
  }

  const columns = [
    { key: 'doctorId', label: 'ID' },
    {
      key: 'fullName',
      label: 'Name',
      render: (r) => `Dr. ${r.fullName}`,
    },
    { key: 'email', label: 'Email' },
    { key: 'specialty', label: 'Specialty' },
    { key: 'qualification', label: 'Qualification' },
    { key: 'designation', label: 'Designation' },
    {
      key: 'experienceYears',
      label: 'Experience',
      render: (r) => `${r.experienceYears} yrs`,
    },
  ];

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Admin</div>
          <h2>Manage doctors</h2>
        </div>

        <button className="btn btn-primary" onClick={openAdd}>
          + Add doctor
        </button>
      </div>

      <form
        onSubmit={handleSearch}
        className="card"
        style={{
          display: "flex",
          gap: "10px",
          alignItems: "flex-end",
          marginBottom: "16px",
        }}
      >
        <div className="field" style={{ flex: 1 }}>
          <label>Filter by Specialty</label>
          <input
            value={specialty}
            onChange={(e) => setSpecialty(e.target.value)}
            placeholder="e.g. Cardiology (leave blank for all)"
          />
        </div>

        <button className="btn btn-outline" type="submit">
          Search
        </button>

        <button
          type="button"
          className="btn btn-primary"
          onClick={() => {
            setSpecialty('');
            loadDoctors();
          }}
        >
          Reset
        </button>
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
            emptyMessage="No doctors on record yet. Add your first doctor to get started."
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
                  onClick={() => handleDelete(row.doctorId)}
                >
                  Delete
                </button>

                <button
                  className="btn btn-primary btn-sm"
                  style={{ marginLeft: "8px" }}
                  onClick={() => {
                    setLoginDoctor(row);
                    setLoginPassword("");
                  }}
                >
                  Create Login
                </button>
              </>
            )}
          />
        )}
      </div>

      {modalOpen && (
        <Modal
          title={isEditing ? 'Edit doctor' : 'Add doctor'}
          onClose={() => setModalOpen(false)}
        >
          <form onSubmit={handleSubmit}>
            {formError && (
              <div className="alert alert-error">{formError}</div>
            )}

            <div className="form-grid">
              <div className="field">
                <label>Full name</label>
                <input
                  value={form.fullName}
                  onChange={(e) =>
                    setForm({ ...form, fullName: e.target.value })
                  }
                  placeholder="Letters and spaces only"
                  required
                />
              </div>

              <div className="field">
                <label>Email</label>
                <input
                  type="email"
                  value={form.email}
                  onChange={(e) =>
                    setForm({ ...form, email: e.target.value })
                  }
                  required
                />
              </div>

              <div className="field">
                <label>
                  {isEditing
                    ? 'Password (leave blank to keep unchanged)'
                    : 'Password'}
                </label>

                <input
                  type="password"
                  value={form.password}
                  onChange={(e) =>
                    setForm({ ...form, password: e.target.value })
                  }
                  placeholder={
                    isEditing ? '••••••••' : 'Enter password'
                  }
                  required={!isEditing}
                />
              </div>

              <div className="field">
                <label>Specialty</label>
                <input
                  value={form.specialty}
                  onChange={(e) =>
                    setForm({ ...form, specialty: e.target.value })
                  }
                  placeholder="e.g. Cardiology"
                  required
                />
              </div>

              <div className="field">
                <label>Qualification</label>
                <input
                  value={form.qualification}
                  onChange={(e) =>
                    setForm({ ...form, qualification: e.target.value })
                  }
                  placeholder="e.g. MBBS, MD"
                  required
                />
              </div>

              <div className="field">
                <label>Designation</label>
                <input
                  value={form.designation}
                  onChange={(e) =>
                    setForm({ ...form, designation: e.target.value })
                  }
                  placeholder="e.g. Consultant"
                  required
                />
              </div>

              <div className="field">
                <label>Experience (years)</label>
                <input
                  type="number"
                  min="0"
                  value={form.experienceYears}
                  onChange={(e) =>
                    setForm({
                      ...form,
                      experienceYears: e.target.value,
                    })
                  }
                  required
                />
              </div>
            </div>

            <div className="modal-actions">
              <button
                type="button"
                className="btn btn-outline"
                onClick={() => setModalOpen(false)}
              >
                Cancel
              </button>

              <button
                type="submit"
                className="btn btn-primary"
                disabled={saving}
              >
                {saving ? 'Saving…' : 'Save doctor'}
              </button>
            </div>
          </form>
        </Modal>
      )}

      {loginDoctor && (
        <Modal
          title="Create Doctor Login"
          onClose={() => setLoginDoctor(null)}
        >
          <form onSubmit={handleCreateLogin}>

            <div className="field">
              <label>Email</label>

              <input
                type="email"
                value={loginDoctor.email}
                disabled
              />
            </div>

            <div className="field">
              <label>Password</label>

              <input
                type="password"
                value={loginPassword}
                onChange={(e) => setLoginPassword(e.target.value)}
                required
              />
            </div>

            <div className="modal-actions">

              <button
                type="button"
                className="btn btn-outline"
                onClick={() => setLoginDoctor(null)}
              >
                Cancel
              </button>

              <button
                type="submit"
                className="btn btn-primary"
                disabled={loginSaving}
              >
                {loginSaving ? "Creating..." : "Create Login"}
              </button>

            </div>

          </form>
        </Modal>
      )}

    </div>
  );
}
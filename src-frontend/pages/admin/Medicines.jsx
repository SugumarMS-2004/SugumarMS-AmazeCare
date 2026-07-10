import React, { useEffect, useState } from 'react';
import DataTable from '../../components/DataTable';
import Modal from '../../components/Modal';
import StatusBadge from '../../components/StatusBadge';
import medicineService from '../../services/medicineService';
import { extractErrorMessage } from '../../api/axiosClient';
import { useToast } from '../../context/ToastContext';

const emptyForm = { medicineId: 1, name: '', isActive: true };

export default function Medicines() {
  const toast = useToast();
  const [medicines, setMedicines] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [filteredMedicines, setFilteredMedicines] = useState([]);
  const [searchName, setSearchName] = useState('');
  const [modalOpen, setModalOpen] = useState(false);
  const [form, setForm] = useState(emptyForm);
  const [isEditing, setIsEditing] = useState(false);
  const [saving, setSaving] = useState(false);
  const [formError, setFormError] = useState('');

  async function loadMedicines() {
    setLoading(true);
    setError('');
    try {
      const data = await medicineService.getAllActive();
      console.log(data[0]);
      setMedicines(data);

      setFilteredMedicines(data);
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { loadMedicines(); }, []);

  function openAdd() {
    setForm(emptyForm);
    setIsEditing(false);
    setFormError('');
    setModalOpen(true);
  }

  function openEdit(med) {
    setForm({ medicineId: med.medicineId, name: med.name || '', isActive: med.isActive });
    setIsEditing(true);
    setFormError('');
    setModalOpen(true);
  }

  function handleSearch(e) {
    e.preventDefault();

    if (!searchName.trim()) {
      setFilteredMedicines(medicines);
      return;
    }

    const filtered = medicines.filter((medicine) =>
      medicine.name
        ?.toLowerCase()
        .includes(searchName.toLowerCase())
    );

    setFilteredMedicines(filtered);
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setFormError('');
    setSaving(true);
    try {
      const payload = { medicineId: form.medicineId, name: form.name, active: form.isActive };
      if (isEditing) {
        await medicineService.update(payload);
        toast.success('Medicine updated.');
      } else {
        await medicineService.add(payload);
        toast.success('Medicine added.');
      }
      setModalOpen(false);
      await loadMedicines();
    } catch (err) {
      setFormError(extractErrorMessage(err));
    } finally {
      setSaving(false);
    }
  }

  async function handleDelete(medicineId) {
    const confirmed = window.confirm(
      "Are you sure you want to delete this medicine?"
    );

    if (!confirmed) return;

    try {
      const message = await medicineService.deleteMedicine(medicineId);

      toast.success(message || "Medicine deleted successfully.");

      await loadMedicines();
    } catch (err) {
      toast.error(extractErrorMessage(err));
    }
  }

  const columns = [
    { key: 'medicineId', label: 'ID' },
    { key: 'name', label: 'Name' },
    {
      key: 'active',
      label: 'Status',
      render: (r) => <StatusBadge status={r.active} />,
    },
  ];

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Admin</div>
          <h2>Manage medicines</h2>
        </div>
        <button className="btn btn-accent" onClick={openAdd}>+ Add medicine</button>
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
          <label>Search Medicine</label>

          <input
            value={searchName}
            onChange={(e) => setSearchName(e.target.value)}
            placeholder="Enter medicine name"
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
            setFilteredMedicines(medicines);
          }}
        >
          Reset
        </button>
      </form>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="card">
        {loading ? (
          <div className="empty-state">Loading medicines…</div>
        ) : (
          <DataTable
            columns={columns}
            rows={filteredMedicines}
            keyField="medicineId"
            emptyMessage="No medicines catalogued yet."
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
                  onClick={() => handleDelete(row.medicineId)}
                >
                  Delete
                </button>
              </>
            )}
          />
        )}
      </div>

      {modalOpen && (
        <Modal title={isEditing ? 'Edit medicine' : 'Add medicine'} onClose={() => setModalOpen(false)}>
          <form onSubmit={handleSubmit}>
            {formError && <div className="alert alert-error">{formError}</div>}
            <div className="form-grid">
              <div className="field">
                <label>Medicine name</label>
                <input value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} required />
              </div>
              <div className="field">
                <label>Status</label>
                <select value={form.isActive ? 'true' : 'false'} onChange={(e) => setForm({ ...form, isActive: e.target.value === 'true' })}>
                  <option value="true">Active</option>
                  <option value="false">Inactive</option>
                </select>
              </div>
            </div>
            <div className="modal-actions">
              <button type="button" className="btn btn-outline" onClick={() => setModalOpen(false)}>Cancel</button>
              <button type="submit" className="btn btn-primary" disabled={saving}>{saving ? 'Saving…' : 'Save medicine'}</button>
            </div>
          </form>
        </Modal>
      )}
    </div>
  );
}
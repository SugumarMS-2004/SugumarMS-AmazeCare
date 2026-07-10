import React, { useEffect, useState, useCallback } from 'react';
import { useParams, useLocation, Link } from 'react-router-dom';
import DataTable from '../../components/DataTable';
import doctorService from '../../services/doctorService';
import consultationService from '../../services/consultationService';
import prescriptionService from '../../services/prescriptionService';
import medicineService from '../../services/medicineService';
import medicalRecordService from '../../services/medicalRecordService';
import appointmentService from '../../services/appointmentService'; // <-- Added this import
import { extractErrorMessage } from '../../api/axiosClient';
import { useToast } from '../../context/ToastContext';

const emptyConsultForm = {
  currentSymptoms: '',
  physicalExamination: '',
  treatmentPlan: '',
  diagnosis: '',
  recommendedTests: '',
};

const emptyPrescriptionForm = { medicineId: '', dosage: '0-0-1', frequency: 'Once daily', timing: 'AF', durationDays: 5 };

export default function ConsultationForm() {
  const { appointmentId } = useParams();
  const location = useLocation();
  const toast = useToast();

  // 1. Keep appointment in a state variable instead of just a local constant
  const [appointment, setAppointment] = useState(location.state?.appointment || null);

  const [doctorId, setDoctorId] = useState(null);
  const [consultation, setConsultation] = useState(null);
  const [prescriptions, setPrescriptions] = useState([]);
  const [medicines, setMedicines] = useState([]);
  const [medicalRecordLogged, setMedicalRecordLogged] = useState(false);

  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [saving, setSaving] = useState(false);

  const [consultForm, setConsultForm] = useState(emptyConsultForm);
  const [rxForm, setRxForm] = useState(emptyPrescriptionForm);
  const [rxSaving, setRxSaving] = useState(false);

  const load = useCallback(async () => {
    setLoading(true);
    setError('');
    try {
      const me = await doctorService.getMyProfile();
      setDoctorId(me.doctorId);

      const meds = await medicineService.getAllActive();
      setMedicines(meds);

      // 2. Fallback: If page was refreshed and state was lost, fetch appointment details directly
      let currentAppointment = appointment;
      if (!currentAppointment) {
        const allAppts = await appointmentService.getByDoctor(me.doctorId);
        currentAppointment = allAppts.find(a => a.appointmentId === Number(appointmentId));
        setAppointment(currentAppointment);
      }

      try {
        const existing = await consultationService.getByAppointment(Number(appointmentId));
        setConsultation(existing);
        if (existing?.consultationId) {
          const rx = await prescriptionService.getByConsultation(existing.consultationId);
          setPrescriptions(rx);
        }
      } catch {
        // No consultation yet for this appointment
        setConsultation(null);
      }
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }, [appointmentId, appointment]);

  useEffect(() => { load(); }, [load]);

  async function handleCreateConsultation(e) {
    e.preventDefault();
    setSaving(true);
    setError('');
    try {
      const payload = {
        appointmentId: Number(appointmentId),
        ...consultForm,
        consultationDate: new Date().toISOString().slice(0, 19),
      };
      const created = await consultationService.save(payload);

      console.log("Created consultation response:", created);
      toast.success('Consultation recorded.');
      setConsultation(created);
    } catch (err) {
      setError(extractErrorMessage(err));
    } finally {
      setSaving(false);
    }
  }

  async function handleAddPrescription(e) {
    e.preventDefault();

    // 3. Robust Verification: Check if consultation instance exists with an ID
    const activeConsultationId = consultation?.consultationId;
    if (!activeConsultationId) {
      toast.error('Cannot add prescription because consultation reference is missing. Please save consultation details first.');
      return;
    }

    setRxSaving(true);
    try {
      const payload = {
        consultationId: Number(activeConsultationId),
        medicineId: Number(rxForm.medicineId),
        dosage: rxForm.dosage,
        frequency: rxForm.frequency,
        timing: rxForm.timing,
        durationDays: Number(rxForm.durationDays),
      };
      await prescriptionService.add(payload);
      toast.success('Prescription added.');
      setRxForm(emptyPrescriptionForm);

      // Fetch updated prescriptions list using the clean variable
      const rx = await prescriptionService.getByConsultation(activeConsultationId);
      setPrescriptions(rx);
    } catch (err) {
      toast.error(extractErrorMessage(err));
    } finally {
      setRxSaving(false);
    }
  }

  async function handleLogMedicalRecord() {
    console.log("Appointment:", appointment);
    console.log("Patient ID:", consultation?.patientId);
    console.log("Doctor ID:", doctorId);
    console.log("Consultation:", consultation);
    console.log("Consultation ID:", consultation?.consultationId);
    if (!consultation?.patientId || !doctorId || !consultation?.consultationId) {
      toast.error("Missing patient/doctor/consultation reference.");
      return;
    }

    const payload = {
      patientId: Number(consultation?.patientId),
      doctorId: Number(doctorId),
      consultationId: Number(consultation.consultationId),
      recordDate: new Date().toISOString().slice(0, 19),
    };

    console.log("Medical Record Payload:", payload);

    try {
      const response = await medicalRecordService.log(payload);
      console.log("Medical Record Response:", response);

      setMedicalRecordLogged(true);
      toast.success("Medical record logged successfully.");
    } catch (err) {
      console.error(err.response);
      toast.error(extractErrorMessage(err));
    }
  }

  const rxColumns = [
    { key: 'medicine', label: 'Medicine', render: (r) => r.medicine?.name || `#${r.medicine?.medicineId}` },
    { key: 'dosage', label: 'Dosage' },
    { key: 'frequency', label: 'Frequency' },
    { key: 'timing', label: 'Timing' },
    { key: 'durationDays', label: 'Duration', render: (r) => `${r.durationDays} days` },
  ];

  if (loading) return <div className="empty-state">Loading consultation…</div>;

  return (
    <div>
      <div className="page-header">
        <div>
          <div className="eyebrow">Doctor</div>
          <h2>Consultation · Appointment #{appointmentId}</h2>
        </div>
        <Link className="btn btn-outline" to="/doctor/appointments">Back to appointments</Link>
      </div>

      {error && <div className="alert alert-error">{error}</div>}

      {appointment && (
        <div className="card">
          <h3 style={{ marginBottom: 6 }}>Patient</h3>
          <p style={{ margin: 0, color: 'var(--color-ink-soft)' }}>
            {appointment.patient?.fullName} · {appointment.patient?.mobileNumber} · Reported: {appointment.symptomsDescription}
          </p>
        </div>
      )}

      {!consultation ? (
        <div className="card">
          <h3>Record consultation details</h3>
          <form onSubmit={handleCreateConsultation}>
            <div className="form-grid">
              <div className="field" style={{ gridColumn: '1 / -1' }}>
                <label>Current symptoms &amp; concerns</label>
                <textarea value={consultForm.currentSymptoms} onChange={(e) => setConsultForm({ ...consultForm, currentSymptoms: e.target.value })} required />
              </div>
              <div className="field" style={{ gridColumn: '1 / -1' }}>
                <label>Physical examination</label>
                <textarea value={consultForm.physicalExamination} onChange={(e) => setConsultForm({ ...consultForm, physicalExamination: e.target.value })} required />
              </div>
              <div className="field" style={{ gridColumn: '1 / -1' }}>
                <label>Diagnosis</label>
                <textarea value={consultForm.diagnosis} onChange={(e) => setConsultForm({ ...consultForm, diagnosis: e.target.value })} required />
              </div>
              <div className="field" style={{ gridColumn: '1 / -1' }}>
                <label>Treatment plan</label>
                <textarea value={consultForm.treatmentPlan} onChange={(e) => setConsultForm({ ...consultForm, treatmentPlan: e.target.value })} required />
              </div>
              <div className="field" style={{ gridColumn: '1 / -1' }}>
                <label>Recommended tests (optional)</label>
                <textarea value={consultForm.recommendedTests} onChange={(e) => setConsultForm({ ...consultForm, recommendedTests: e.target.value })} />
              </div>
            </div>
            <div className="modal-actions" style={{ justifyContent: 'flex-start', marginTop: 16 }}>
              <button className="btn btn-primary" type="submit" disabled={saving}>{saving ? 'Saving…' : 'Save consultation'}</button>
            </div>
          </form>
        </div>
      ) : (
        <>
          <div className="card">
            <h3>Consultation record</h3>
            <div className="form-grid">
              <div><strong>Diagnosis</strong><p>{consultation.diagnosis}</p></div>
              <div><strong>Treatment plan</strong><p>{consultation.treatmentPlan}</p></div>
              <div><strong>Physical examination</strong><p>{consultation.physicalExamination}</p></div>
              <div><strong>Recommended tests</strong><p>{consultation.recommendedTests || '—'}</p></div>
            </div>

          </div>


        </>
      )}
    </div>
  );
}
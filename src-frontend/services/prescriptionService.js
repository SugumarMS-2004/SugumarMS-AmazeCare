import axiosClient from '../api/axiosClient';

const prescriptionService = {
  add: (prescriptionDto) => axiosClient.post('/api/prescriptions/add', prescriptionDto).then((r) => r.data),
  update: (prescriptionDto) => axiosClient.put('/api/prescriptions/update', prescriptionDto).then((r) => r.data),
  getById: (id) => axiosClient.get(`/api/prescriptions/get/${id}`).then((r) => r.data),
  getByConsultation: (consultationId) =>
    axiosClient.get(`/api/prescriptions/get/consultation/${consultationId}`).then((r) => r.data),
  getByMedicine: (medicineId) =>
    axiosClient.get(`/api/prescriptions/get/medicine/${medicineId}`).then((r) => r.data),
  deleteByDosage: (dosage) =>
    axiosClient.delete(`/api/prescriptions/detele/dosage/${encodeURIComponent(dosage)}`).then((r) => r.data),
};

export default prescriptionService;

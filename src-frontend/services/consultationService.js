import axiosClient from '../api/axiosClient';

const consultationService = {
  save: (consultationDto) => axiosClient.post('/api/consultations/add', consultationDto).then((r) => r.data),
  updateDate: (id, consultationDate) =>
    axiosClient.put(`/api/consultations/update/${id}/date`, consultationDate).then((r) => r.data),
  getByAppointment: (appointmentId) =>
    axiosClient.get(`/api/consultations/get/appointment/${appointmentId}`).then((r) => r.data),
  searchByDiagnosis: (diagnosis) =>
    axiosClient.get(`/api/consultations/search/${encodeURIComponent(diagnosis)}`).then((r) => r.data),
  getAll: () => axiosClient.get('/api/consultations/getall').then((r) => r.data),
  delete: (id) => axiosClient.delete(`/api/consultations/delete/${id}`).then((r) => r.data),
};

export default consultationService;

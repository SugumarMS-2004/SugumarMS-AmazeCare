import axiosClient from '../api/axiosClient';

const appointmentService = {

  schedule: (appointmentDto) => axiosClient.post('/api/appointments/schedule', appointmentDto).then((r) => r.data),


  updateStatus: (id, status) =>
    axiosClient.put(`/api/appointments/update/${id}/status/${status}`).then((r) => r.data),

  getByPatient: (patientId) => axiosClient.get(`/api/appointments/get/patient/${patientId}`).then((r) => r.data),
  getByDoctor: (doctorId) => axiosClient.get(`/api/appointments/get/doctor/${doctorId}`).then((r) => r.data),
  searchBySymptoms: (symptoms) =>
    axiosClient.get(`/api/appointments/search/${encodeURIComponent(symptoms)}`).then((r) => r.data),


  getAll: () => axiosClient.get('/api/appointments/getall').then((r) => r.data),
  deleteAppointment: (id) => axiosClient.delete(`/api/appointments/delete/${id}`).then((r) => r.data),


  addAdmin: (appointmentDto) => axiosClient.post('/api/admin/add/appointments', appointmentDto).then((r) => r.data),
  updateAdmin: (appointmentDto) => axiosClient.put('/api/admin/update/appointments', appointmentDto).then((r) => r.data),
  deleteAdmin: (id) => axiosClient.delete(`/api/admin/appointments/${id}`).then((r) => r.data),
  getAllAdmin: () => axiosClient.get('/api/admin/getall/appointments').then((r) => r.data),
};

export default appointmentService;

import axiosClient from '../api/axiosClient';

const medicalRecordService = {
  log: (medicalRecordDto) => axiosClient.post('/api/medical-records/log', medicalRecordDto).then((r) => r.data),
  updateDate: (id, recordDate) =>
    axiosClient.put(`/api/medical-records/update/${id}/date`, recordDate).then((r) => r.data),
  getById: (id) => axiosClient.get(`/api/medical-records/get/${id}`).then((r) => r.data),
  getByPatient: (patientId) =>
    axiosClient.get(`/api/medical-records/get/patient/${patientId}`).then((r) => r.data),
  getByDoctor: (doctorId) =>
    axiosClient.get(`/api/medical-records/get/doctor/${doctorId}`).then((r) => r.data),
  getAll: () => axiosClient.get('/api/medical-records/getall').then((r) => r.data),
  delete: (id) => axiosClient.delete(`/api/medical-records/delete/${id}`).then((r) => r.data),
};

export default medicalRecordService;

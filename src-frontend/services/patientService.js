import axiosClient from '../api/axiosClient';

const patientService = {
  
  signUp: (patientDto) => axiosClient.post('/api/patients/signup', patientDto).then((r) => r.data),

  
  updateProfile: (patientDto) => axiosClient.put('/api/patients/update/profile', patientDto).then((r) => r.data),
  getProfile: (id) => axiosClient.get(`/api/patients/get/profile/${id}`).then((r) => r.data),

 
  getMyProfile: () => axiosClient.get('/api/patients/me').then((r) => r.data),

 
  getAllPatients: () => axiosClient.get('/api/patients/getall').then((r) => r.data),
  deleteProfileByName: (fullName) =>
    axiosClient.delete(`/api/patients/delete/profile/${encodeURIComponent(fullName)}`).then((r) => r.data),
  searchPatientsByName: (fullName) =>
  axiosClient
    .get(`/api/patients/search/${encodeURIComponent(fullName)}`)
    .then((r) => r.data),
  
  addPatientAdmin: (patientDto) => axiosClient.post('/api/admin/add/patients', patientDto).then((r) => r.data),
  updatePatientAdmin: (patientDto) => axiosClient.put('/api/admin/update/patients', patientDto).then((r) => r.data),
  deletePatientAdmin: (id) => axiosClient.delete(`/api/admin/patients/${id}`).then((r) => r.data),
  getAllPatientsAdmin: () => axiosClient.get('/api/admin/getall/patients').then((r) => r.data),
};

export default patientService;

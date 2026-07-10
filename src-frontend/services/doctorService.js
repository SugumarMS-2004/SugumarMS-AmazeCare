import axiosClient from '../api/axiosClient';

const doctorService = {

  addDoctor: (doctorDto) => axiosClient.post('/api/admin/add/doctors', doctorDto).then((r) => r.data),
  updateDoctor: (doctorDto) => axiosClient.put('/api/admin/update/doctors', doctorDto).then((r) => r.data),
  deleteDoctor: (id) => axiosClient.delete(`/api/doctors/delete/${id}`).then((r) => r.data),
  getDoctorByIdAdmin: (id) => axiosClient.get(`/api/admin/doctors/${id}`).then((r) => r.data),
  getAllDoctorsAdmin: () => axiosClient.get('/api/admin/getall/doctors').then((r) => r.data),


  getAllActiveDoctors: () => axiosClient.get('/api/doctors/getall').then((r) => r.data),
  getDoctorsBySpecialty: (specialty) =>
    axiosClient.get(`/api/doctors/get/specialty/${encodeURIComponent(specialty)}`).then((r) => r.data),
  getDoctorProfile: (id) => axiosClient.get(`/api/doctors/get/profile/${id}`).then((r) => r.data),


  getMyProfile: () => axiosClient.get('/api/doctors/me').then((r) => r.data),
};

export default doctorService;

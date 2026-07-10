import axiosClient from '../api/axiosClient';

const medicineService = {
  add: (medicineDto) => axiosClient.post('/api/medicines/add', medicineDto).then((r) => r.data),
  update: (medicineDto) => axiosClient.put('/api/medicines/update', medicineDto).then((r) => r.data),
  getById: (id) => axiosClient.get(`/api/medicines/get/${id}`).then((r) => r.data),
  getAllActive: () => axiosClient.get('/api/medicines/getall').then((r) => r.data),
  deleteMedicine: (id) => axiosClient.delete(`/api/medicines/delete/${id}`).then((r) => r.data),
};

export default medicineService;

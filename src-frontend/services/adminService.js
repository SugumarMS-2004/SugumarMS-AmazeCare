import axiosClient from '../api/axiosClient';

const adminService = {
  getReportSummary: () => axiosClient.get('/api/admin/reports/summary').then((r) => r.data),
};

export default adminService;

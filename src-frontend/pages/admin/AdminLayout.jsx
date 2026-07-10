import React from 'react';
import DashboardLayout from '../../components/DashboardLayout';

const navItems = [
  { to: '/admin', label: 'Overview', end: true },
  { to: '/admin/doctors', label: 'Doctors' },
  { to: '/admin/patients', label: 'Patients' },
  { to: '/admin/appointments', label: 'Appointments' },
  { to: '/admin/medicines', label: 'Medicines' },
];

export default function AdminLayout() {
  return <DashboardLayout navItems={navItems} roleLabel="Admin" />;
}

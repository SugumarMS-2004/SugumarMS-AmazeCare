import React from 'react';
import DashboardLayout from '../../components/DashboardLayout';

const navItems = [
  { to: '/doctor', label: 'Overview', end: true },
  { to: '/doctor/appointments', label: 'My appointments' },

];

export default function DoctorLayout() {
  return <DashboardLayout navItems={navItems} roleLabel="Doctor" />;
}

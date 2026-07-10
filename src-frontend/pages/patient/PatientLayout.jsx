import React from 'react';
import DashboardLayout from '../../components/DashboardLayout';

const navItems = [
  { to: '/patient', label: 'Overview', end: true },
  { to: '/patient/book', label: 'Book appointment' },
  { to: '/patient/appointments', label: 'My appointments' },

];

export default function PatientLayout() {
  return <DashboardLayout navItems={navItems} roleLabel="Patient" />;
}

import React from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './context/AuthContext';
import { ToastProvider } from './context/ToastContext';
import ProtectedRoute from './routes/ProtectedRoute';

import LoginPage from './pages/LoginPage';
import PatientSignup from './pages/PatientSignup';
import Unauthorized from './pages/Unauthorized';

import AdminLayout from './pages/admin/AdminLayout';
import AdminHome from './pages/admin/AdminHome';
import Doctors from './pages/admin/Doctors';
import Patients from './pages/admin/Patients';
import Appointments from './pages/admin/Appointments';
import Medicines from './pages/admin/Medicines';

import DoctorLayout from './pages/doctor/DoctorLayout';
import DoctorHome from './pages/doctor/DoctorHome';
import DoctorMyAppointments from './pages/doctor/MyAppointments';
import ConsultationForm from './pages/doctor/ConsultationForm';


import PatientLayout from './pages/patient/PatientLayout';
import PatientHome from './pages/patient/PatientHome';
import BookAppointment from './pages/patient/BookAppointment';
import PatientMyAppointments from './pages/patient/MyAppointments';


function RootRedirect() {
  const { isAuthenticated, role } = useAuth();
  if (!isAuthenticated) return <Navigate to="/login" replace />;
  const home = { ADMIN: '/admin', DOCTOR: '/doctor', PATIENT: '/patient' }[role] || '/unauthorized';
  return <Navigate to={home} replace />;
}

export default function App() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <ToastProvider>
          <Routes>
            <Route path="/" element={<RootRedirect />} />
            <Route path="/login" element={<LoginPage />} />
            <Route path="/signup" element={<PatientSignup />} />
            <Route path="/unauthorized" element={<Unauthorized />} />

            <Route element={<ProtectedRoute allowedRoles={['ADMIN']} />}>
              <Route element={<AdminLayout />}>
                <Route path="/admin" element={<AdminHome />} />
                <Route path="/admin/doctors" element={<Doctors />} />
                <Route path="/admin/patients" element={<Patients />} />
                <Route path="/admin/appointments" element={<Appointments />} />
                <Route path="/admin/medicines" element={<Medicines />} />
              </Route>
            </Route>

            <Route element={<ProtectedRoute allowedRoles={['DOCTOR']} />}>
              <Route element={<DoctorLayout />}>
                <Route path="/doctor" element={<DoctorHome />} />
                <Route path="/doctor/appointments" element={<DoctorMyAppointments />} />
                <Route path="/doctor/consultation/:appointmentId" element={<ConsultationForm />} />
                
              </Route>
            </Route>

            <Route element={<ProtectedRoute allowedRoles={['PATIENT']} />}>
              <Route element={<PatientLayout />}>
                <Route path="/patient" element={<PatientHome />} />
                <Route path="/patient/book" element={<BookAppointment />} />
                <Route path="/patient/appointments" element={<PatientMyAppointments />} />
          
              </Route>
            </Route>

            <Route path="*" element={<Navigate to="/" replace />} />
          </Routes>
        </ToastProvider>
      </AuthProvider>
    </BrowserRouter>
  );
}

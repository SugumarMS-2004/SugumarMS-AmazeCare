package com.hexaware.amazecare.spring.rest.service;

import java.util.List;
import java.time.LocalDateTime;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;

public interface AppointmentService {
	

	    public Appointment scheduleAppointment(AppointmentDTO appointmentDto);

	    public Appointment updateAppointmentStatus(int appointmentId, String status);

	    public List<Appointment> getAppointmentsByPatient(int patientId);

	    public List<Appointment> getAppointmentsByDoctor(int doctorId);

	    public List<Appointment> getAppointmentsBySymptoms(String symptoms);

	    public List<Appointment> getAllAppointments();

	    public void deleteAppointment(int appointmentId);
}
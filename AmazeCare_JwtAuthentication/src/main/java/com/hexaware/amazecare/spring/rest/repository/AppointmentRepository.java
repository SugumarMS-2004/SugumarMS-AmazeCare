package com.hexaware.amazecare.spring.rest.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hexaware.amazecare.spring.rest.entity.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    
	
	@Query("SELECT a.id, p.fullName,d.fullName, a.appointmentDate, a.status FROM Appointment a JOIN a.patient p JOIN a.doctor d ")
	public List<Object[]> getReportSummary(); 
	
    public List<Appointment> findByPatientPatientId(int patientId);
    
    public List<Appointment> findByDoctorDoctorId(int doctorId);
    
    public List<Appointment> findBySymptomsDescription(String symptoms);
		
	
}



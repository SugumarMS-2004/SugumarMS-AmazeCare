package com.hexaware.amazecare.spring.rest.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hexaware.amazecare.spring.rest.entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {
    
	List<Patient> findByFullNameContainingIgnoreCase(String fullName);
    
    public void deleteByFullName(String fullName);

    Optional<Patient> findByEmail(String email);
}
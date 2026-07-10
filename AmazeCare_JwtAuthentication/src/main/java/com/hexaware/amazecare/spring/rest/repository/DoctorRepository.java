package com.hexaware.amazecare.spring.rest.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hexaware.amazecare.spring.rest.entity.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
    
    
  
    
    
    public List<Doctor> findBySpecialty(String specialty);

    Optional<Doctor> findByEmail(String email);
}
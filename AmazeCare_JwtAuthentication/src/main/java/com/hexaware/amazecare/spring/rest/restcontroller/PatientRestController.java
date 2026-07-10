package com.hexaware.amazecare.spring.rest.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.entity.Patient;
import com.hexaware.amazecare.spring.rest.repository.PatientRepository;
import com.hexaware.amazecare.spring.rest.service.PatientService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/patients")
public class PatientRestController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private PatientRepository patientRepository;

    
    
    @PostMapping("/signup")
    public Patient signUp(@RequestBody @Valid PatientDTO patientDto) {
        return patientService.signUp(patientDto);
    }

   
    @GetMapping("/me")
    @PreAuthorize("hasAuthority('PATIENT')")
    public Patient getMyProfile(Authentication authentication) {
        String email = authentication.getName();
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "No patient profile found for logged-in user: " + email));
    }

 
    @PutMapping("/update/profile")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'ADMIN')")
    public Patient updatePatientProfile(@RequestBody @Valid PatientDTO patientDto) {
        return patientService.updatePatientProfile(patientDto);
    }

   
    @GetMapping("/get/profile/{id}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public PatientDTO getPatientProfile(@PathVariable int id) {
        return patientService.getPatientProfile(id);
    }
    
    
    @GetMapping("/search/{fullName}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public List<Patient> searchPatientsByName(@PathVariable String fullName) {
        return (patientService.searchPatientsByName(fullName));
    }
    

    @GetMapping("/getall")
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }


    @DeleteMapping("/delete/profile/{fullName}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deletePatientProfile(@PathVariable String fullName) {
        patientService.deletePatientProfile(fullName);
        return "Patient profile with name '" + fullName + "' was successfully removed.";
    }
}
package com.hexaware.amazecare.spring.rest.restcontroller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.repository.DoctorRepository;
import com.hexaware.amazecare.spring.rest.service.DoctorService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/doctors")
public class DoctorRestController {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private DoctorRepository doctorRepository;

   
    @GetMapping("/me")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public Doctor getMyProfile(Authentication authentication) {
        String email = authentication.getName();
        return doctorRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "No doctor profile found for logged-in user: " + email));
    }

    @PostMapping("/register")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Doctor registerDoctor(@RequestBody @Valid DoctorDTO doctorDto) {
        return doctorService.registerDoctor(doctorDto);
    }

    @PutMapping("/update")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'ADMIN')")
    public Doctor updateDoctor(@RequestBody @Valid DoctorDTO doctorDto) {
        return doctorService.updateDoctor(doctorDto);
    }

    @GetMapping("/get/profile/{id}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public DoctorDTO getDoctorProfile(@PathVariable int id) {
        return doctorService.getDoctorProfile(id);
    }

    @GetMapping("/get/specialty/{specialty}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public List<Doctor> getDoctorsBySpecialty(@PathVariable String specialty) {
        return doctorService.getDoctorsBySpecialty(specialty);
    }

    @GetMapping("/getall")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public List<Doctor> getAllActiveDoctors() {
        return doctorService.getAllActiveDoctors();
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteDoctor(@PathVariable int id) {
        doctorService.deleteDoctor(id);
        return "Doctor profile removed successfully.";
    }
}
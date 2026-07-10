package com.hexaware.amazecare.spring.rest.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.dto.MedicineDTO;
import com.hexaware.amazecare.spring.rest.entity.Medicine;
import com.hexaware.amazecare.spring.rest.service.MedicineService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/medicines")
public class MedicineRestController {

    @Autowired
    private MedicineService medicineService;

 
    @PostMapping("/add")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Medicine addMedicine(@RequestBody @Valid MedicineDTO medicineDto) {
        return medicineService.addMedicine(medicineDto);
    }

  
    @PutMapping("/update")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Medicine updateMedicine(@RequestBody @Valid MedicineDTO medicineDto) {
        return medicineService.updateMedicine(medicineDto);
    }

   
    @GetMapping("/get/{id}")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'PATIENT', 'ADMIN')")
    public MedicineDTO getMedicineById(@PathVariable int id) {
        return medicineService.getMedicineById(id);
    }

    
    @GetMapping("/getall")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'PATIENT', 'ADMIN')")
    public List<Medicine> getAllActiveMedicines() {
        return medicineService.getAllActiveMedicines();
    }

  
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteMedicine(@PathVariable int id) {
        medicineService.deleteMedicine(id);
        return "Medicine record successfully removed.";
    }
}
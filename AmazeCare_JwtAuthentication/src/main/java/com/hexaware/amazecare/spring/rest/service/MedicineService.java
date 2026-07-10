package com.hexaware.amazecare.spring.rest.service;

import java.util.List;
import com.hexaware.amazecare.spring.rest.entity.Medicine;
import com.hexaware.amazecare.spring.rest.dto.MedicineDTO;

public interface MedicineService {
    
    public Medicine addMedicine(MedicineDTO medicineDto);
    
    public  Medicine updateMedicine(MedicineDTO medicineDto);
    
    
    
    public MedicineDTO getMedicineById(int medicineId);
    
    public List<Medicine> getAllActiveMedicines();
    
    public void deleteMedicine(int medicineId);
}
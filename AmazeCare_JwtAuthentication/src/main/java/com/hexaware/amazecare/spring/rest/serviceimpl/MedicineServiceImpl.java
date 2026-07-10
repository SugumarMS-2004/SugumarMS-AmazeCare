package com.hexaware.amazecare.spring.rest.serviceimpl;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.Medicine;
import com.hexaware.amazecare.spring.rest.dto.MedicineDTO;
import com.hexaware.amazecare.spring.rest.repository.MedicineRepository;
import com.hexaware.amazecare.spring.rest.service.MedicineService;

@Service
@Transactional
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    @Override
    public Medicine addMedicine(MedicineDTO medicineDto) {
        Medicine medicine = new Medicine();
        
        medicine.setName(medicineDto.getName());
        medicine.setActive(medicineDto.isActive());
        
        return medicineRepository.save(medicine);
    }

    @Override
    public Medicine updateMedicine(MedicineDTO medicineDto) {
        
    	Medicine medicine = new Medicine();
        
        medicine.setName(medicineDto.getName());
        medicine.setActive(medicineDto.isActive());
        
        return medicineRepository.save(medicine);
    }

    @Override
    public MedicineDTO getMedicineById(int medicineId) {
        Medicine medicine = medicineRepository.findById(medicineId)
                .orElseThrow(() -> new RuntimeException("Medicine record fetch failed! ID not found: " + medicineId));
        
        MedicineDTO medicineDto = new MedicineDTO();
        
        medicineDto.setName(medicine.getName());
        medicineDto.setActive(medicine.isActive());

        return medicineDto;
    }

    @Override
    public List<Medicine> getAllActiveMedicines() {
        return medicineRepository.findAll();
    }

    @Override
    public void deleteMedicine(int id) {

        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        medicineRepository.delete(medicine);
    }
}
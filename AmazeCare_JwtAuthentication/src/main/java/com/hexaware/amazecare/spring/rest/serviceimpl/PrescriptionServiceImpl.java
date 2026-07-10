package com.hexaware.amazecare.spring.rest.serviceimpl;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.Prescription;
import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.entity.Medicine;
import com.hexaware.amazecare.spring.rest.dto.PrescriptionDTO;

import com.hexaware.amazecare.spring.rest.repository.PrescriptionRepository;
import com.hexaware.amazecare.spring.rest.service.PrescriptionService;
import com.hexaware.amazecare.spring.rest.repository.ConsultationRepository;
import com.hexaware.amazecare.spring.rest.repository.MedicineRepository;

@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Override
    public Prescription addPrescription(PrescriptionDTO prescriptionDto) {
        Prescription prescription = new Prescription();
        
       
        System.out.println("DTO Consultation ID = " + prescriptionDto.getConsultationId());
        
        
        Consultation consultation = consultationRepository.findById(prescriptionDto.getConsultationId())
                .orElseThrow(() -> new RuntimeException("Consultation record not found for ID: " + prescriptionDto.getConsultationId()));
        
        Medicine medicine = medicineRepository.findById(prescriptionDto.getMedicineId())
                .orElseThrow(() -> new RuntimeException("Medicine record not found for ID: " + prescriptionDto.getMedicineId()));
        
        
        System.out.println("Consultation Entity ID = " + consultation.getConsultationId());
        prescription.setConsultation(consultation);
        prescription.setConsultation(consultation);

        System.out.println(
            "Prescription Consultation ID before save = "
            + prescription.getConsultation().getConsultationId()
        );
        prescription.setMedicine(medicine);
        prescription.setDosage(prescriptionDto.getDosage());
        prescription.setFrequency(prescriptionDto.getFrequency());
        prescription.setTiming(prescriptionDto.getTiming());
        prescription.setDurationDays(prescriptionDto.getDurationDays());
         
        
        return prescriptionRepository.save(prescription);
    }

    @Override
    public Prescription updatePrescription(PrescriptionDTO prescriptionDto) {
        Prescription existingPrescription = new Prescription();
        Consultation consultation = consultationRepository.findById(prescriptionDto.getConsultationId())
                .orElseThrow(() -> new RuntimeException("Consultation record not found for ID: " + prescriptionDto.getConsultationId()));
        
        Medicine medicine = medicineRepository.findById(prescriptionDto.getMedicineId())
                .orElseThrow(() -> new RuntimeException("Medicine record not found for ID: " + prescriptionDto.getMedicineId()));
        
        
        existingPrescription.setConsultation(consultation);
        existingPrescription.setMedicine(medicine);
        existingPrescription.setDosage(prescriptionDto.getDosage());
        existingPrescription.setFrequency(prescriptionDto.getFrequency());
        existingPrescription.setTiming(prescriptionDto.getTiming());
        existingPrescription.setDurationDays(prescriptionDto.getDurationDays());

        return prescriptionRepository.save(existingPrescription);
    }

    @Override
    public PrescriptionDTO getRecordById(int prescriptionId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new RuntimeException("Prescription record fetch failed! ID not found: " + prescriptionId));
        
        PrescriptionDTO prescriptionDto = new PrescriptionDTO();
        
        prescriptionDto.setConsultationId(prescription.getConsultation().getConsultationId());
        prescriptionDto.setMedicineId(prescription.getMedicine().getMedicineId());
        prescriptionDto.setDosage(prescription.getDosage());
        prescriptionDto.setFrequency(prescription.getFrequency());
        prescriptionDto.setTiming(prescription.getTiming());
        prescriptionDto.setDurationDays(prescription.getDurationDays());

        return prescriptionDto;
    }

    @Override
    public List<Prescription> getByConsultation(int consultationId) {
        return prescriptionRepository.findByConsultationConsultationId(consultationId);
    }

    @Override
    public List<Prescription> getMedicineByPrescription(int medicineId) {
        return prescriptionRepository.findByMedicineMedicineId(medicineId);
    }

    @Override
    public void deletePrescription(String dosage) {
       
        prescriptionRepository.deleteByDosage(dosage);
    }
}
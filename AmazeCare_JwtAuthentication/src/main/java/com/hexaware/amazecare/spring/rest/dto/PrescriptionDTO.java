package com.hexaware.amazecare.spring.rest.dto;

import org.springframework.stereotype.Component;
import jakarta.validation.constraints.*;

@Component
public class PrescriptionDTO {

    @Min(value = 1, message = "Consultation ID must be greater than 0")
    private int consultationId; 

    @Min(value = 1, message = "Medicine ID must be greater than 0")
    private int medicineId;    

    @NotBlank(message = "Dosage must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9\\- ]+$", message = "Dosage can contain letters, numbers, spaces and hyphens")
    private String dosage;

    @NotBlank(message = "Frequency must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9\\- ]+$", message = "Frequency can contain letters, numbers, spaces and hyphens")
    private String frequency;

    @NotBlank(message = "Timing instructions must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9\\- ]+$", message = "Timing can contain letters, numbers, spaces and hyphens")
    private String timing;

    @Min(value = 1, message = "Duration must be at least 1 day")
    private int durationDays;

    public PrescriptionDTO() {}

    public PrescriptionDTO(int consultationId, int medicineId, String dosage, String frequency, String timing, int durationDays) {
        this.consultationId = consultationId;
        this.medicineId = medicineId;
        this.dosage = dosage;
        this.frequency = frequency;
        this.timing = timing;
        this.durationDays = durationDays;
    }

    // Getters and Setters
    public int getConsultationId() { return consultationId; }
    public void setConsultationId(int consultationId) { this.consultationId = consultationId; }

    public int getMedicineId() { return medicineId; }
    public void setMedicineId(int medicineId) { this.medicineId = medicineId; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public String getTiming() { return timing; }
    public void setTiming(String timing) { this.timing = timing; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
}
package com.hexaware.amazecare.spring.rest.entity;

import jakarta.persistence.*;



import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medicine_id")
    private int medicineId;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "is_active")
    private boolean isActive;
    
    @JsonIgnore
    @OneToMany(mappedBy = "medicine", cascade = CascadeType.ALL)
    
    private List<Prescription> prescriptions;

    public Medicine() {}
    
    

    public Medicine(int medicineId, String name, boolean isActive, List<Prescription> prescriptions) {
		super();
		this.medicineId = medicineId;
		this.name = name;
		this.isActive = isActive;
		this.prescriptions = prescriptions;
	}



	public int getMedicineId() {
		return medicineId;
	}



	public void setMedicineId(int medicineId) {
		this.medicineId = medicineId;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public boolean isActive() {
		return isActive;
	}



	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}



	public List<Prescription> getPrescriptions() {
		return prescriptions;
	}



	public void setPrescriptions(List<Prescription> prescriptions) {
		this.prescriptions = prescriptions;
	}



	
   
    
   

}
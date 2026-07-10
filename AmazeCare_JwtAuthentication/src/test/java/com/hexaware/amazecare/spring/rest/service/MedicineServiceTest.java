package com.hexaware.amazecare.spring.rest.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.dto.MedicineDTO;
import com.hexaware.amazecare.spring.rest.entity.Medicine;

@SpringBootTest
@Transactional
class MedicineServiceTest {

    @Autowired
    private MedicineService medicineService;

    @Autowired
    private MedicineDTO medicineDto;

    private Integer medicineId;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {

    }

    @BeforeEach
    void setUp() {

        medicineDto.setName("Paracetamol");
        medicineDto.setActive(true);

        Medicine medicine = medicineService.addMedicine(medicineDto);
        medicineId = medicine.getMedicineId();
    }

    @Test
    void testAddMedicine() {

        MedicineDTO medicine = medicineService.getMedicineById(medicineId);

        assertNotNull(medicine);
        
        assertEquals("Paracetamol", medicine.getName());
        assertTrue(medicine.isActive());
    }

    @Test
    void testUpdateMedicine() {

       
        medicineDto.setName("Amoxicillin");
        medicineDto.setActive(true);

        Medicine updated = medicineService.updateMedicine(medicineDto);

        assertNotNull(updated);
        
        assertEquals("Amoxicillin", updated.getName());
    }

    @Test
    void testGetMedicineById() {

        MedicineDTO resultDto = null;

        try {
            resultDto = medicineService.getMedicineById(medicineId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(resultDto);
        
        assertEquals("Paracetamol", resultDto.getName());
        assertTrue(resultDto.isActive());
    }

    @Test
    void testGetAllActiveMedicines() {

        List<Medicine> list = null;

        try {
            list = medicineService.getAllActiveMedicines();
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(list);
        assertTrue(list.size() > 0);
    }

    @Test
    void testDeleteMedicine() {

        medicineService.deleteMedicine(medicineId);

        try {
            medicineService.getMedicineById(medicineId);
            fail("Should have thrown a RuntimeException because the medicine ID was deleted.");
        } catch (RuntimeException e) {
            assertNotNull(e.getMessage());
        }
    }
}
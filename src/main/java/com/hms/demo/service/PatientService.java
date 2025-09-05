package com.hms.demo.service;

import com.hms.demo.controller.BillController;
import com.hms.demo.models.Patient;
import com.hms.demo.repository.IPatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private IPatientRepository  patientRepository;

    private static final Logger logger = LoggerFactory.getLogger(BillController.class);

    public Patient createPatient(Patient patient) {

        try{
            logger.info("Created Patient : {}", patient);
            return patientRepository.save(patient);

        } catch(Exception e){
            logger.error("Error creating patient: " + e.getMessage());
            return null;
        }

    }

public Page<Patient> getAllPatients(int page, int size) {
        try{
            Pageable pageable = PageRequest.of(page, size);
            return patientRepository.findAll(pageable);
        } catch(Exception e){
            logger.error("Error fetching all patients: " + e.getMessage());
            return null;
        }

    }


    public Patient getPatientById(Long id) {
        try{
            Optional<Patient> patient= patientRepository.findById(id);
            return patient.orElse(null);
        } catch(Exception e){
            logger.error("Error fetching patient by ID: " + e.getMessage());
            return null;
        }

    }

    public Patient updatePatient(Long id, Patient updatedPatient) {


      try{  return patientRepository.findById(id).map(patient -> {
            patient.setName(updatedPatient.getName());
            patient.setAge(updatedPatient.getAge());
            patient.setGender(updatedPatient.getGender());
            patient.setAddress(updatedPatient.getAddress());
            patient.setPhoneNumber(updatedPatient.getPhoneNumber());
            return patientRepository.save(patient);
        }).orElse(null);} catch(Exception e){
            logger.error("Error updating patient: " + e.getMessage());
            return null;
        }
    }

    public void deletePatient(Long id) {

       try{
           patientRepository.deleteById(id);
           logger.info("Deleted Patient with ID: {}", id);}
       catch(Exception e){
            logger.error("Error deleting patient: " + e.getMessage());
        }
    }


}



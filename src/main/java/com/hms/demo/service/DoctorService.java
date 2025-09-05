package com.hms.demo.service;

import com.hms.demo.models.Doctor;
import com.hms.demo.repository.IDoctorRepository;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private IDoctorRepository doctorRepository;

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(DoctorService.class);

    public Doctor createDoctor(Doctor doctor) {
        try {
            logger.info("Creating Doctor: {}", doctor);
            return doctorRepository.save(doctor);
        } catch (Exception e) {
            logger.error("Error creating doctor: " + e.getMessage());
            return null;
        }
    }


    public Doctor getDoctorById(Long id){

        try{
            Optional<Doctor> doctor= doctorRepository.findById(id);
            return doctor.orElse(null);
        } catch(Exception e){
            logger.error("Error fetching doctor by ID: " + e.getMessage());
            return null;

        }

    }


    public Page<Doctor> getAllDoctors(int page, int size) {
        try{

            Pageable pageable = PageRequest.of(page, size);
           return   doctorRepository.findAll(pageable);
        } catch(Exception e){
            logger.error("Error fetching all doctors: " + e.getMessage());
            return null;
        }

    }
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        try{
            Optional<Doctor> doctorOptional = doctorRepository.findById(id);
            if (doctorOptional.isPresent()) {
                Doctor doctor = doctorOptional.get();
                doctor.setName(updatedDoctor.getName());
                doctor.setSpecialization(updatedDoctor.getSpecialization());
                // set other fields as needed
                Doctor savedDoctor = doctorRepository.save(doctor);
                logger.info("Updated Doctor: {}", savedDoctor);
                return savedDoctor;
            } else {
                logger.warn("Doctor with ID {} not found for update", id);
                return null;
            }
        } catch(Exception e){
            logger.error("Error updating doctor: " + e.getMessage());
            return null;
        }

    }


    public void deleteDoctor(Long id) {

        try{
            doctorRepository.deleteById(id);
            logger.info("Deleted Patient with ID: {}", id);}
        catch(Exception e){
            logger.error("Error deleting patient: " + e.getMessage());
        }
    }






}











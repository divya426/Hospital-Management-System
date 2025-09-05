package com.hms.demo.service;


import com.hms.demo.models.Appointment;
import com.hms.demo.repository.IAppointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AppointmentService {


    private IAppointmentRepository appointmentRepository;

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);


    public Appointment createAppointment(Appointment appointment) {
        try{
            logger.info("Created Appointment : {}", appointment);
            return appointmentRepository.save(appointment);
        } catch(Exception e){
            logger.error("Error creating appointment: " + e.getMessage());
            return null;
        }
    }


    public Appointment getAppointmentById(Long id) {
        try{
            Optional<Appointment> appointment= appointmentRepository.findById(id);
            return appointment.orElse(null);
        } catch(Exception e){
            logger.error("Error fetching appointment by ID: " + e.getMessage());
            return null;
        }
    }


    public Page<Appointment> getAllAppointments(int page, int size) {
        try{
             Pageable pageable = PageRequest.of(page, size);
             return appointmentRepository.findAll(pageable);

        } catch(Exception e){
            logger.error("Error fetching all appointments: " + e.getMessage());
            return null;
        }
    }


    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        try{
            Optional<Appointment> appointmentOptional = appointmentRepository.findById(id);
            if (appointmentOptional.isPresent()) {
                Appointment existingAppointment = appointmentOptional.get();
                // Update fields of existingAppointment with values from updatedAppointment
                existingAppointment.setDate(updatedAppointment.getDate());
                existingAppointment.setDoctorId(updatedAppointment.getDoctorId());

                existingAppointment.setDate(updatedAppointment.getDate());
                // Add other fields as necessary

                return appointmentRepository.save(existingAppointment);
            } else {
                logger.warn("Appointment with ID {} not found for update.", id);
                return null;
            }
        } catch(Exception e){
            logger.error("Error updating appointment: " + e.getMessage());
            return null;
        }
    }


    public void deleteAppointment(Long id) {
        try{
            appointmentRepository.deleteById(id);
        } catch(Exception e){
            logger.error("Error deleting appointment: " + e.getMessage());
        }

    }


}




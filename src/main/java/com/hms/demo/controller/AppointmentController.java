package com.hms.demo.controller;

import com.hms.demo.models.Appointment;
import com.hms.demo.models.Patient;
import com.hms.demo.repository.IAppointmentRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private IAppointmentRepository appointmentRepository;
    
    
    @PostMapping("/create")
    public ResponseEntity<Appointment> createAppointment(@RequestParam Appointment appointment){
       Appointment savedAppointment= appointmentRepository.save(appointment);

       return new ResponseEntity<Appointment>(savedAppointment,HttpStatus.CREATED);

    }


    @GetMapping("/all")
    public ResponseEntity<List<Appointment>> getAllAppointments(){
        return new ResponseEntity<List<Appointment>>(appointmentRepository.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAppointmentById(@PathVariable Long id){

        Optional<Appointment> appointment=appointmentRepository.findById(id);
        if(appointment.isPresent())
        {
            return new ResponseEntity<>(appointment, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Appointment not found", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/appointment/{id}")
    public ResponseEntity<?> updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment appointmentRequest) {

        Optional<Appointment> oldAppointmentOpt = appointmentRepository.findById(id);

        if (oldAppointmentOpt.isPresent()) {
            Appointment oldAppointment = oldAppointmentOpt.get();

            // Copy new values into existing object (ignoring the ID)
            BeanUtils.copyProperties(appointmentRequest, oldAppointment, "id");

            Appointment updatedAppointment = appointmentRepository.save(oldAppointment);

            return new ResponseEntity<>(updatedAppointment, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Appointment not found", HttpStatus.NOT_FOUND);
        }
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAppointment(@PathVariable Long id){
        Optional<Appointment> appointment=appointmentRepository.findById(id);
        if(appointment.isPresent())
        {
            appointmentRepository.deleteById(id);
            return new ResponseEntity< String>("Appointment is deleted", HttpStatus.OK);
        }
        else {
            return new ResponseEntity<String>("Appointment is not deleted", HttpStatus.NOT_FOUND);
        }
    }
;
    
    

}

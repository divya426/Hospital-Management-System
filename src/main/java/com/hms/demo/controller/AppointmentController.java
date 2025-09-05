package com.hms.demo.controller;

import com.hms.demo.models.Appointment;
import com.hms.demo.models.Patient;
import com.hms.demo.repository.IAppointmentRepository;
import com.hms.demo.service.AppointmentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    
    
    @PostMapping("/create")
    public ResponseEntity<Appointment> createAppointment(@RequestParam Appointment appointment){
       Appointment savedAppointment= appointmentService.createAppointment(appointment);

       return new ResponseEntity<Appointment>(savedAppointment,HttpStatus.CREATED);

    }


    @GetMapping("/all")
    public ResponseEntity<Page<Appointment>> getAllAppointments(@RequestParam(defaultValue = "0") int page,
                                                             @RequestParam(defaultValue = "10") int size){
        Page<Appointment> appointments= appointmentService.getAllAppointments(page,size);
        return new ResponseEntity<Page<Appointment>>(appointments, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id){

        Appointment appointment=appointmentService.getAppointmentById(id);

            return new ResponseEntity<Appointment>(appointment, HttpStatus.NOT_FOUND);

    }

    @PutMapping("/appointment/{id}")
    public ResponseEntity<?> updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment appointmentRequest) {
        return new ResponseEntity<Appointment>(appointmentService.updateAppointment(id, appointmentRequest), HttpStatus.OK);

    }



    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAppointment(@PathVariable Long id){
        appointmentService.deleteAppointment(id);
        return new ResponseEntity<String>("Appointment deleted successfully", HttpStatus.NO_CONTENT);
    }
;
    
    

}

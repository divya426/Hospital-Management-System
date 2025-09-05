package com.hms.demo.service;

import com.hms.demo.controller.BillController;
import com.hms.demo.models.Bill;
import com.hms.demo.models.Patient;
import com.hms.demo.repository.IBillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BillService {



    private static final Logger logger = LoggerFactory.getLogger(BillController.class);

    @Autowired
    private IBillRepository billRepository;

    public Bill createBill(Bill bill) {

        try{
            return billRepository.save(bill);
        }catch(Exception e)
        {
            logger.error("Error creating bill: " + e.getMessage());
            return null;
        }
    }


    public Bill getBillById(Long id) {

        try{
            Optional<Bill> bill= billRepository.findById(id);
            return bill.orElse(null);

        }catch(Exception e)
        {
            logger.error("Error fetching bill by ID: " + e.getMessage());
            return null;
        }
    }



    public Page<Bill> getAllBills(int page, int size) {
        try{
            Pageable pageable = PageRequest.of(page, size);
            return billRepository.findAll(pageable);
        } catch(Exception e){
            logger.error("Error fetching all patients: " + e.getMessage());
            return null;
        }

    }

    public void deleteBill(Long id) {
        try{
            billRepository.deleteById(id);
        } catch(Exception e){
            logger.error("Error deleting bill: " + e.getMessage());
        }

    }

    public Bill updateBill(Long id, Bill updatedBill) {
        try{
            return billRepository.findById(id).map(bill -> {
                bill.setAmount(updatedBill.getAmount());
                bill.setPatientId(updatedBill.getPatientId());
                bill.setAge(updatedBill.getAge());
                bill.setStatus(updatedBill.getStatus());
                // set other fields as needed
                return billRepository.save(bill);
            }).orElse(null);
        } catch(Exception e){
            logger.error("Error updating bill: " + e.getMessage());
            return null;
        }
    }






}












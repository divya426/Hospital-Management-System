package com.hms.demo.controller;

import com.hms.demo.models.Bill;
import com.hms.demo.models.Patient;
import com.hms.demo.repository.IBillRepository;
import com.hms.demo.service.BillService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/bills")
public class BillController {

private static final Logger logger = LoggerFactory.getLogger(BillController.class);
    @Autowired
    private BillService billService;

    @GetMapping
    public ResponseEntity<Page<Bill>> getAllBills(@RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "10") int size) {
        Page<Bill> bills = billService.getAllBills(page, size);

        return ResponseEntity.ok(bills);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Bill> getBillById(@PathVariable Long id) {
        Bill bill = billService.getBillById(id);
        return ResponseEntity.ok(bill);
    }

    @PostMapping
    public ResponseEntity<Bill> createBill(@RequestBody Bill bill) {
        Bill savedBill = billService.createBill(bill);
        logger.info("Created Bill: {}", savedBill);
        return ResponseEntity.ok(savedBill);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bill> updateBill(@PathVariable Long id, @RequestBody Bill billDetails) {
        Bill updatedBill = billService.updateBill(id, billDetails);
        return ResponseEntity.ok(updatedBill);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable Long id) {
         billService.deleteBill(id);
        return ResponseEntity.noContent().build();
    }

}

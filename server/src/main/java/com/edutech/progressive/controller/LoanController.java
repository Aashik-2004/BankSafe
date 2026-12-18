package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Loan;
import com.edutech.progressive.service.LoanService;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/loans")
public class LoanController {
 
    private final LoanService loanService;
 
    @Autowired
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }
 
    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans() {
 
        return ResponseEntity.ok(
                loanService.getAllLoans());
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(
            @PathVariable("id") Long id) {
 
        Loan loan = loanService.getLoanById(id);
 
        if (loan == null) {
            return ResponseEntity.notFound().build();
        }
 
        return ResponseEntity.ok(loan);
    }
 
    @PostMapping
    public ResponseEntity<Loan> createLoan(
            @RequestBody Loan loan) {
 
        Loan savedLoan = loanService.createLoan(loan);
 
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedLoan);
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateLoan(
            @PathVariable("id") Long id,
            @RequestBody Loan loan) {
 
        loan.setId(id);
 
        loanService.updateLoan(loan);
 
        return ResponseEntity.ok().build();
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(
            @PathVariable("id") Long id) {
 
        loanService.deleteLoan(id);
 
        return ResponseEntity.status(204).build();
    }
}
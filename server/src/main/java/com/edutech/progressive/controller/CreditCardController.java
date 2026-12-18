package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.CreditCard;
import com.edutech.progressive.service.CreditCardService;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/credit-cards")
public class CreditCardController {
 
    private final CreditCardService creditCardService;
 
    @Autowired
    public CreditCardController(
            CreditCardService creditCardService) {
 
        this.creditCardService = creditCardService;
    }
 
    @GetMapping
    public ResponseEntity<List<CreditCard>> getAllCreditCards() {
 
        try {
 
            return ResponseEntity.ok(
                    creditCardService.getAllCreditCards());
 
        } catch (Exception e) {
 
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<CreditCard> getCreditCardById(
            @PathVariable("id") Long id) {
 
        try {
 
            CreditCard creditCard =
                    creditCardService.getCreditCardById(id);
 
            if (creditCard == null) {
                return ResponseEntity.notFound().build();
            }
 
            return ResponseEntity.ok(creditCard);
 
        } catch (Exception e) {
 
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
 
    @PostMapping
    public ResponseEntity<CreditCard> createCreditCard(
            @RequestBody CreditCard creditCard) {
 
        try {
 
            CreditCard savedCard =
                    creditCardService.createCreditCard(creditCard);
 
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedCard);
 
        } catch (IllegalArgumentException |
                 DataIntegrityViolationException e) {
 
            return ResponseEntity.badRequest().build();
 
        } catch (Exception e) {
 
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateCreditCard(
            @PathVariable("id") Long id,
            @RequestBody CreditCard creditCard) {
 
        try {
 
            CreditCard existingCard =
                    creditCardService.getCreditCardById(id);
 
            if (existingCard == null) {
                return ResponseEntity.notFound().build();
            }
 
            creditCard.setId(id);
 
            creditCardService.updateCreditCard(creditCard);
 
            return ResponseEntity.ok().build();
 
        } catch (IllegalArgumentException |
                 DataIntegrityViolationException e) {
 
            return ResponseEntity.badRequest().build();
 
        } catch (Exception e) {
 
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCreditCard(
            @PathVariable("id") Long id) {
 
        try {
 
            CreditCard existingCard =
                    creditCardService.getCreditCardById(id);
 
            if (existingCard == null) {
                return ResponseEntity.notFound().build();
            }
 
            creditCardService.deleteCreditCard(id);
 
            return ResponseEntity.noContent().build();
 
        } catch (Exception e) {
 
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
}
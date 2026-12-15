package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.exception.CustomerAlreadyExistsException;
import com.edutech.progressive.service.impl.CustomerServiceImplArraylist;
import com.edutech.progressive.service.impl.CustomerServiceImplJpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerServiceImplArraylist customerServiceArrayList;

    @Autowired
    private CustomerServiceImplJpa customerServiceJpa;

    @GetMapping
    public ResponseEntity<List<Customers>> getAllCustomers()
            throws SQLException {

        return ResponseEntity.ok(
                customerServiceJpa.getAllCustomers());
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Customers> getCustomerById(
            @PathVariable("customerId") int customerId)
            throws SQLException {

        Customers customer =
                customerServiceJpa.getCustomerById(customerId);

        if (customer == null) {

            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(customer);
    }

    @PostMapping
    public ResponseEntity<?> addCustomer(
            @RequestBody Customers customers)
            throws SQLException {

        try {

            int result = customerServiceJpa.addCustomer(customers);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(result);

        } catch (CustomerAlreadyExistsException e) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(e.getMessage());
        }
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<?> updateCustomer(
            @PathVariable("customerId") int customerId,
            @RequestBody Customers customers)
            throws SQLException {

        try {

            customers.setCustomerId(customerId);

            customerServiceJpa.updateCustomer(customers);

            return ResponseEntity.ok().build();

        } catch (CustomerAlreadyExistsException e) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable("customerId") int customerId)
            throws SQLException {

        customerServiceJpa.deleteCustomer(customerId);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{customerId}/transactions")
    public ResponseEntity<List<Transactions>>
            getAllTransactionsByCustomerId(
                    @PathVariable("customerId") int customerId) {

        return ResponseEntity.ok(Collections.emptyList());
    }

    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Customers>>
            getAllCustomersFromArrayList()
            throws SQLException {

        return ResponseEntity.ok(
                customerServiceArrayList.getAllCustomers());
    }

    @GetMapping("/fromArrayList/all")
    public ResponseEntity<List<Customers>>
            getAllCustomersSortedByNameFromArrayList()
            throws SQLException {

        return ResponseEntity.ok(
                customerServiceArrayList
                        .getAllCustomersSortedByName());
    }

    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addCustomersToArrayList(
            @RequestBody Customers customers)
            throws SQLException {

        int result =
                customerServiceArrayList.addCustomer(customers);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }
}
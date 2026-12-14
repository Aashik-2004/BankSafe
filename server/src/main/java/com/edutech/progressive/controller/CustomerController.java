
package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.entity.Transactions;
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
        return new ResponseEntity<>(
                customerServiceJpa.getAllCustomers(),
                HttpStatus.OK);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Customers> getCustomerById(
            @PathVariable("customerId") int customerId)
            throws SQLException {

        return new ResponseEntity<>(
                customerServiceJpa.getCustomerById(customerId),
                HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Integer> addCustomer(
            @RequestBody Customers customers)
            throws SQLException {

        int result = customerServiceJpa.addCustomer(customers);

        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<Void> updateCustomer(
            @PathVariable("customerId") int customerId,
            @RequestBody Customers customers)
            throws SQLException {

        customers.setCustomerId(customerId);
        customerServiceJpa.updateCustomer(customers);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable("customerId") int customerId)
            throws SQLException {

        customerServiceJpa.deleteCustomer(customerId);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/{customerId}/transactions")
    public ResponseEntity<List<Transactions>>
            getAllTransactionsByCustomerId(
                    @PathVariable("customerId") int customerId) {

        return new ResponseEntity<>(
                Collections.emptyList(), HttpStatus.OK);
    }

    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Customers>>
            getAllCustomersFromArrayList()
            throws SQLException {

        return new ResponseEntity<>(
                customerServiceArrayList.getAllCustomers(),
                HttpStatus.OK);
    }

    @GetMapping("/fromArrayList/all")
    public ResponseEntity<List<Customers>>
            getAllCustomersSortedByNameFromArrayList()
            throws SQLException {

        return new ResponseEntity<>(
                customerServiceArrayList.getAllCustomersSortedByName(),
                HttpStatus.OK);
    }

    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addCustomersToArrayList(
            @RequestBody Customers customers)
            throws SQLException {

        int result = customerServiceArrayList.addCustomer(customers);

        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}

package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.service.impl.TransactionServiceImplJpa;
import com.edutech.progressive.service.impl.AccountServiceImplJpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionServiceImplJpa transactionServiceImplJpa;
    private final AccountServiceImplJpa accountServiceImplJpa;

    @Autowired
    public TransactionController(
            TransactionServiceImplJpa transactionServiceImplJpa,
            AccountServiceImplJpa accountServiceImplJpa) {

        this.transactionServiceImplJpa = transactionServiceImplJpa;
        this.accountServiceImplJpa = accountServiceImplJpa;
    }

    @GetMapping
    public List<Transactions> getAllTransactions() {
        return transactionServiceImplJpa.getAllTransactions();
    }

    @GetMapping("/{transactionId}")
    public Transactions getTransactionById(
            @PathVariable("transactionId") int transactionId) {

        return transactionServiceImplJpa.getTransactionById(
                transactionId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public int addTransaction(
            @RequestBody Transactions transaction) {

        try {
            return transactionServiceImplJpa.addTransaction(transaction);
        } catch (SQLException e) {
            return -1;
        }
    }

    @PutMapping("/{transactionId}")
    public void updateTransaction(
            @PathVariable("transactionId") int transactionId,
            @RequestBody Transactions transaction) {

        transaction.setTransactionId(transactionId);

        transactionServiceImplJpa.updateTransaction(transaction);
    }

    @DeleteMapping("/{transactionId}")
    public void deleteTransaction(
            @PathVariable("transactionId") int transactionId) {

        transactionServiceImplJpa.deleteTransaction(transactionId);
    }

    @GetMapping("/user/{customerId}")
    public List<Transactions> getAllTransactionsByCustomerId(
            @PathVariable("customerId") int customerId) {

        try {
            return transactionServiceImplJpa
                    .getTransactionsByCustomerId(customerId);
        } catch (SQLException e) {
            return Collections.emptyList();
        }
    }
}
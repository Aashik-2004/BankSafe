package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Transactions;

import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.exception.OutOfBalanceException;
import com.edutech.progressive.exception.WithdrawalLimitException;

import com.edutech.progressive.service.impl.TransactionServiceImplJpa;
import com.edutech.progressive.service.impl.AccountServiceImplJpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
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
    public ResponseEntity<List<Transactions>> getAllTransactions() {

        return ResponseEntity.ok(
                transactionServiceImplJpa.getAllTransactions());
    }

    @GetMapping("/{transactionId}")
    @PreAuthorize("hasAuthority('ADMIN') or " +
            "@customerLoginService.ownsTransaction(authentication.name, #p0)")
    public ResponseEntity<Transactions> getTransactionById(
            @PathVariable("transactionId") int transactionId) {

        Transactions transaction =
                transactionServiceImplJpa
                        .getTransactionById(transactionId);

        if (transaction == null) {

            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(transaction);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN') or " +
            "@customerLoginService.ownsAccount(authentication.name, #p0.accountId)")
    public ResponseEntity<?> addTransaction(
            @RequestBody Transactions transaction) {

        try {

            double amount = transaction.getAmount();
            String type = transaction.getTransactionType();

            if (!Double.isFinite(amount) || amount <= 0) {

                return ResponseEntity.badRequest()
                        .body("Transaction amount must be positive");
            }

            if (!"CREDIT".equalsIgnoreCase(type)
                    && !"DEPOSIT".equalsIgnoreCase(type)
                    && !"DEBIT".equalsIgnoreCase(type)
                    && !"WITHDRAWAL".equalsIgnoreCase(type)
                    && !"WITHDRAW".equalsIgnoreCase(type)) {

                return ResponseEntity.badRequest()
                        .body("Invalid transaction type");
            }

            accountServiceImplJpa.getAccountById(
                    transaction.getAccountId());

            transaction.setTransactionId(0);

            int result = transactionServiceImplJpa
                    .addTransaction(transaction);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(result);

        } catch (WithdrawalLimitException | OutOfBalanceException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());

        } catch (AccountNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());

        } catch (SQLException e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unable to complete transaction");
        }
    }

    @PutMapping("/{transactionId}")
    public ResponseEntity<Void> updateTransaction(
            @PathVariable("transactionId") int transactionId,
            @RequestBody Transactions transaction) {

        transaction.setTransactionId(transactionId);

        transactionServiceImplJpa.updateTransaction(transaction);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{transactionId}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable("transactionId") int transactionId) {

        transactionServiceImplJpa.deleteTransaction(transactionId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{customerId}")
    @PreAuthorize("hasAuthority('ADMIN') or " +
            "@customerLoginService.ownsCustomer(authentication.name, #p0)")
    public ResponseEntity<?> getAllTransactionsByCustomerId(
            @PathVariable("customerId") int customerId) {

        try {

            return ResponseEntity.ok(
                    transactionServiceImplJpa
                            .getTransactionsByCustomerId(customerId));

        } catch (AccountNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());

        } catch (SQLException e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unable to retrieve transactions");
        }
    }
}
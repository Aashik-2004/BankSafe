package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.service.impl.AccountServiceImplJpa;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountServiceImplJpa accountServiceImplJpa;

    public AccountController(
            AccountServiceImplJpa accountServiceImplJpa) {

        this.accountServiceImplJpa = accountServiceImplJpa;
    }

    @GetMapping
    public ResponseEntity<List<Accounts>> getAllAccounts() {

        try {

            return ResponseEntity.ok(
                    accountServiceImplJpa.getAllAccounts());

        } catch (SQLException e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.emptyList());
        }
    }

    @GetMapping("/{accountId}")
    @PreAuthorize("hasAuthority('ADMIN') or " +
            "@customerLoginService.ownsAccount(authentication.name, #p0)")
    public ResponseEntity<?> getAccountById(
            @PathVariable("accountId") int accountId) {

        try {

            return ResponseEntity.ok(
                    accountServiceImplJpa.getAccountById(accountId));

        } catch (AccountNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAuthority('ADMIN') or " +
            "@customerLoginService.ownsCustomer(authentication.name, #p0)")
    public ResponseEntity<List<Accounts>> getAccountsByUser(
            @PathVariable("userId") String userId) {

        try {

            return ResponseEntity.ok(
                    accountServiceImplJpa.getAccountsByUser(
                            Integer.parseInt(userId)));

        } catch (NumberFormatException e) {

            return ResponseEntity.badRequest().build();

        } catch (SQLException e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.emptyList());
        }
    }

    @PostMapping
    public ResponseEntity<Integer> addAccount(
            @RequestBody Accounts accounts) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountServiceImplJpa.addAccount(accounts));
    }

    @PutMapping("/{accountId}")
    public ResponseEntity<Void> updateAccount(
            @PathVariable("accountId") int accountId,
            @RequestBody Accounts accounts) {

        accounts.setAccountId(accountId);

        accountServiceImplJpa.updateAccount(accounts);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> deleteAccount(
            @PathVariable("accountId") int accountId) {

        accountServiceImplJpa.deleteAccount(accountId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/sortedByBalance")
    public ResponseEntity<List<Accounts>>
            getAllAccountsSortedByBalance() throws SQLException {

        return ResponseEntity.ok(
                accountServiceImplJpa
                        .getAllAccountsSortedByBalance());
    }
}
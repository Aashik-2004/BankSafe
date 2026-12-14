
package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.service.impl.AccountServiceImplJpa;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountServiceImplJpa accountServiceImplJpa;

    public AccountController(AccountServiceImplJpa accountServiceImplJpa) {
        this.accountServiceImplJpa = accountServiceImplJpa;
    }

    @GetMapping
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountServiceImplJpa.getAllAccounts();
    }

    @GetMapping("/{accountId}")
    public Accounts getAccountById(
            @PathVariable("accountId") int accountId) {
        return accountServiceImplJpa.getAccountById(accountId);
    }

    @GetMapping("/user/{userId}")
    public List<Accounts> getAccountsByUser(
            @PathVariable("userId") String userId)
            throws SQLException {
        return accountServiceImplJpa.getAccountsByUser(
                Integer.parseInt(userId));
    }

   @PostMapping
@ResponseStatus(HttpStatus.CREATED)
public int addAccount(@RequestBody Accounts accounts) {
    return accountServiceImplJpa.addAccount(accounts);
}

    @PutMapping("/{accountId}")
    public void updateAccount(
            @PathVariable("accountId") int accountId,
            @RequestBody Accounts accounts) {
        accounts.setAccountId(accountId);
        accountServiceImplJpa.updateAccount(accounts);
    }

    @DeleteMapping("/{accountId}")
    public void deleteAccount(
            @PathVariable("accountId") int accountId) {
        accountServiceImplJpa.deleteAccount(accountId);
    }

    @GetMapping("/sortedByBalance")
    public List<Accounts> getAllAccountsSortedByBalance()
            throws SQLException {
        return accountServiceImplJpa.getAllAccountsSortedByBalance();
    }
}

package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.AccountService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

@Service
public class AccountServiceImplJpa implements AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    public AccountServiceImplJpa(
            AccountRepository accountRepository) {

        this.accountRepository = accountRepository;
    }

    @Override
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountRepository.findAll();
    }

    @Override
    public List<Accounts> getAccountsByUser(int customerId)
            throws SQLException {

        return accountRepository
                .getAccountsByCustomerCustomerId(customerId);
    }

    @Override
    public Accounts getAccountById(int accountId) {

        Accounts account =
                accountRepository.findByAccountId(accountId);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account not found with ID: " + accountId);
        }

        return account;
    }

    @Override
    public int addAccount(Accounts accounts) {

        Accounts saved = accountRepository.save(accounts);

        return saved != null ? saved.getAccountId() : -1;
    }

    @Override
    public void updateAccount(Accounts accounts) {
        accountRepository.save(accounts);
    }

    @Override
    @Transactional
    public void deleteAccount(int accountId) {

        transactionRepository.deleteByAccountId(accountId);

        accountRepository.deleteById(accountId);
    }

    @Override
    public List<Accounts> getAllAccountsSortedByBalance()
            throws SQLException {

        List<Accounts> accounts = accountRepository.findAll();

        Collections.sort(accounts);

        return accounts;
    }
}
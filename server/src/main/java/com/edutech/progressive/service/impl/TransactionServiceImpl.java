package com.edutech.progressive.service.impl;

import com.edutech.progressive.dao.TransactionDAO;
import com.edutech.progressive.entity.Transactions;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TransactionServiceImpl {

    // Data Access Object for transaction operations
    private TransactionDAO transactionDAO;

    // Constructor to initialize TransactionServiceImpl with a DAO instance
    public TransactionServiceImpl(TransactionDAO transactionDAO) {
        this.transactionDAO = transactionDAO;
    }

    // Retrieves all transactions from the DAO
    public List<Transactions> getAllTransactions() throws SQLException {
        return transactionDAO.getAllTransactions();
    }

    // Retrieves a specific transaction by ID from the DAO
    public Transactions getTransactionById(int transactionId) throws SQLException {
        return transactionDAO.getTransactionById(transactionId);
    }

    // Adds a new transaction and returns the generated ID
    public int addTransaction(Transactions transaction) throws SQLException {
        return transactionDAO.addTransaction(transaction);
    }

    // Updates an existing transaction's details
    public void updateTransaction(Transactions transaction) throws SQLException {
        transactionDAO.updateTransaction(transaction);
    }

    // Deletes a transaction by its ID
    public void deleteTransaction(int transactionId) throws SQLException {
        transactionDAO.deleteTransaction(transactionId);
    }

    // Retrieves all transactions associated with a specific customer ID 
    // (currently not implemented, returning empty list as placeholder)
    public List<Transactions> getTransactionsByCustomerId(int customerId) throws SQLException {
        // Note: The DAO interface for Day 8 does not have a method for this yet.
        // Returning an empty list for now to prevent compilation errors.
        return new ArrayList<>(); 
    }
}
package com.edutech.progressive.service.impl;
import com.edutech.progressive.dao.AccountDAO;
import com.edutech.progressive.dao.AccountDAOImpl;
import com.edutech.progressive.entity.Accounts;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class AccountServiceImpl  {
    private AccountDAO accountDAO;//data access obj for acc operations

    //constructor to initialize the account DAO
    public AccountServiceImpl(AccountDAO accountDAO){
        this.accountDAO = accountDAO;
    }
    public List<Accounts> getAllAccounts()throws SQLException{
        return accountDAO.getAllAccounts();
    }
    public int addAccount(Accounts accounts) throws SQLException{
        //adds new acc and returns generated id (currently -1)
        return accountDAO.addAccount(accounts);
    }
    public List <Accounts> getAllAccountsSortedByBalance() throws SQLException{
        List<Accounts> accounts = accountDAO.getAllAccounts();
        if(accounts!=null){
            Collections.sort(accounts);
        }
        return accounts;
    }
    // public List<Accounts> getAccountsByUser(int userId)throws SQLException{
    //     returns all accs of the user (currently null)
    //     return null;
    // }
    public Accounts getAccountById(int accountId)throws SQLException{
        return accountDAO.getAccountById(accountId);
    }
    public void updateAccount(Accounts accounts) throws SQLException{
        accountDAO.updateAccount(accounts);
    }
    public void deleteAccount(int accountId)throws SQLException{
        accountDAO.deleteAccount(accountId);
    }

}
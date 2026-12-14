package com.edutech.progressive.dao;
import com.edutech.progressive.entity.Accounts; 
import java.sql.SQLException; 
import java.util.ArrayList; 
import java.util.List; 
public class AccountDAOImpl implements AccountDAO {
    private List<Accounts> accountsList = new ArrayList<>();
    @Override
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountsList;
    }
    public List<Accounts> getAllAccountsByCustomer(int customer_id) throws SQLException {
        return new ArrayList<>();
    }
    @Override
        public Accounts getAccountById(int accountId) throws SQLException {
            return null;
        }
        @Override
            public int addAccount(Accounts accounts) throws SQLException {
                return -1;
            }
            @Override
                public void updateAccount(Accounts accounts) throws SQLException {

                }@Override
                public void deleteAccount(int accountId) throws SQLException {
                    
                } } 
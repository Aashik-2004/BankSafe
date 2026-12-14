package com.edutech.progressive.dao; 
import com.edutech.progressive.entity.Transactions; 
import java.sql.SQLException; 
import java.util.ArrayList; 
import java.util.List; 
public class TransactionDAOImpl implements TransactionDAO 
{
    @Override
    public List<Transactions> getAllTransactions() throws SQLException {
        return new ArrayList<>();
    }
    @Override
        public Transactions getTransactionById(int transactionId) throws SQLException {
            return null;
        }
            @Override
            public int addTransaction(Transactions transaction) throws SQLException {
                return -1;
            }
            @Override
            public void updateTransaction(Transactions transaction) throws SQLException {

            }
            @Override
            public void deleteTransaction(int transactionId) throws SQLException{

            }
        }
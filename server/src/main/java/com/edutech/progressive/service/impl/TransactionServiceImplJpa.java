package com.edutech.progressive.service.impl; 
import com.edutech.progressive.entity.Transactions; 
import com.edutech.progressive.repository.AccountRepository; 
import com.edutech.progressive.repository.TransactionRepository; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 
import java.sql.SQLException; import java.util.List; 
@Service
public class TransactionServiceImplJpa {
    TransactionRepository transactionRepository;
    AccountRepository accountRepository;
    public TransactionServiceImplJpa() {

    }
    @Autowired
     public TransactionServiceImplJpa(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
     }
    public List<Transactions> getAllTransactions() throws SQLException {
        return null;
    }
    public Transactions getTransactionById(int transactionId) throws SQLException {
        return null;
    }
    public int addTransaction(Transactions transaction) throws SQLException {
        return -1;}
        public void updateTransaction(Transactions transaction) throws SQLException {

        }
        public void deleteTransaction(int transactionId) throws SQLException {

        }
          public List<Transactions> getTransactionsByCustomerId(int customerId) throws SQLException {
            return null;
        } }
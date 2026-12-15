package com.edutech.progressive.entity; 
import java.util.Date; 
import javax.persistence.Entity; 
import javax.persistence.GeneratedValue; 
import javax.persistence.GenerationType; 
import javax.persistence.Id; 
import javax.persistence.JoinColumn; 
import javax.persistence.ManyToOne; 
@Entity 
public class Transactions 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int transactionId;
    private double amount;
    private String transactionType;
    private Date transactionDate;
    @ManyToOne
    @JoinColumn(name = "accountId")
    private Accounts account;
    public Transactions() {

    }
    public Transactions(int transactionId, int accountId, double amount, Date transactionDate, String transactionType) 
    {
        this.transactionId = transactionId;
        setAccountId(accountId);
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.transactionType = transactionType;
    }public int getTransactionId() {
        return transactionId;
    }
    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }
        public int getAccountId() {
            return account != null ? account.getAccountId() : 0;
        }
        public void setAccountId(int accountId) {
            if (this.account == null) {
                this.account = new Accounts();
            }this.account.setAccountId(accountId);
        }
            public Accounts getAccount() {
                return account;
            }
            public void setAccount(Accounts account) {
                this.account = account;
            }public double getAmount() {
                return amount;
            }public void setAmount(double amount) {
                this.amount = amount;
            }
            public String getTransactionType() {
                return transactionType;
            }
            public void setTransactionType(String transactionType) {
                this.transactionType = transactionType;
            }public Date getTransactionDate() {
                return transactionDate;
            }
            public void setTransactionDate(Date transactionDate) {
                this.transactionDate = transactionDate;
            }
            public Accounts getAccounts() {
                return this.account;
}

public void setAccounts(Accounts accounts) {
    this.account = accounts;
}
        } 

package com.edutech.progressive.entity;

import javax.persistence.*;

@Entity
public class Accounts implements Comparable<Accounts> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accountId;

    @ManyToOne
    @JoinColumn(name = "customerId")
    private Customers customer;

    private double balance;

    public Accounts() {
    }

    public Accounts(int accountId, int customerId, double balance) {
        this.accountId = accountId;
        setCustomerId(customerId);
        this.balance = balance;
    }

    public Accounts(int accountId, Customers customer, double balance) {
        this.accountId = accountId;
        this.customer = customer;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
    }

    public int getCustomerId() {
        return customer != null ? customer.getCustomerId() : 0;
    }

    public void setCustomerId(int customerId) {
        if (customerId == 0) {
            this.customer = null;
        } else {
            this.customer = new Customers();
            this.customer.setCustomerId(customerId);
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public int compareTo(Accounts otherAccounts) {
        return Double.compare(this.balance, otherAccounts.getBalance());
    }
}

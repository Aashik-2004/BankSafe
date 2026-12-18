package com.edutech.progressive.entity;
 
import javax.persistence.*;
 
@Entity
@Table(name = "loan")
public class Loan {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_id")
    private Long id;
 
    @Column(name = "loan_type")
    private String loanType;
 
    private double amount;
 
    private int duration;
 
    public Loan() {
    }
 
    public Loan(Long id, String loanType,
                double amount, int duration) {
 
        this.id = id;
        this.loanType = loanType;
        this.amount = amount;
        this.duration = duration;
    }
 
    public Long getId() {
        return id;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public String getLoanType() {
        return loanType;
    }
 
    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }
 
    public double getAmount() {
        return amount;
    }
 
    public void setAmount(double amount) {
        this.amount = amount;
    }
 
    public int getDuration() {
        return duration;
    }
 
    public void setDuration(int duration) {
        this.duration = duration;
    }
}
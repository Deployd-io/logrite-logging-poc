package com.logrite.poc.model;

public class Loan {

    private String id;
    private String customerId;
    private double amount;
    private String status;

    public Loan() {
    }

    public Loan(
            String id,
            String customerId,
            double amount) {

        this.id = id;
        this.customerId = customerId;
        this.amount = amount;
        this.status = "SUBMITTED";
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
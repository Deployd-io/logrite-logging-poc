package com.logrite.poc.model;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Loan {
private static final Logger log = LoggerFactory.getLogger(Loan.class);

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
		log.warn("setStatus(status)={}): HIPAA-AUDIT: State change recorded for the audit trail", status);
    }
}
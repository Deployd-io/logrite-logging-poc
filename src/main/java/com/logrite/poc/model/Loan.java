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
		log.info("Loan(id,customerId,amount)={},{},{}: SOC2-AUDIT [CC7.1]: System operation completed", id, customerId, amount);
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
		log.info("getStatus()=null): SOC2-AUDIT [CC7.1]: System operation completed");
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
		log.info("setStatus(status)={}): SOC2-AUDIT [CC7.1]: System operation completed with status {}", status, status);
    }
}
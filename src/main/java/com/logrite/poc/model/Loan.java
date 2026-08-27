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
	log.debug(">>> Entering Loan()");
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
		log.debug(">>> Entering getId()");
        return id;
    }

    public String getCustomerId() {
		log.debug(">>> Entering getCustomerId()");
		log.debug("<<< Exiting getCustomerId()");
        return customerId;
    }

    public double getAmount() {
		log.debug(">>> Entering getAmount()");
		log.debug("<<< Exiting getAmount()");
        return amount;
    }

    public String getStatus() {
		log.debug(">>> Entering getStatus()");
		log.debug("<<< Exiting getStatus()");
        return status;
    }

    public void setStatus(String status) {
		log.debug(">>> Entering setStatus(status={})", status);
        this.status = status;
		log.debug("<<< Exiting setStatus(status={})", status);
    }
}
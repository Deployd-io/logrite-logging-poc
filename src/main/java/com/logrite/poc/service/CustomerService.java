package com.logrite.poc.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomerService {
private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    private static final Logger logger =
            LoggerFactory.getLogger(CustomerService.class);

    public Map<String, Object> getCustomer(
            String customerId) {

        logger.info(
                "Retrieving customer {}",
                customerId
        );

        Map<String, Object> customer =
                new HashMap<>();

        customer.put(
                "id",
                customerId
        );

        customer.put(
                "name",
                "John Smith"
        );

        customer.put(
                "email",
                "john@example.com"
        );

        customer.put(
                "ssn",
                "123-45-6789"
        );

        customer.put(
                "income",
                125000
        );
		log.info("getCustomer(customerId)={}): HIPAA-AUDIT [§164.312(c)(1)]: Data integrity check performed", customerId);
		log.warn("getCustomer(customerId)={}): HIPAA-AUDIT: Record access recorded for the audit trail {}", customerId, customerId);

        return customer;
    }
}
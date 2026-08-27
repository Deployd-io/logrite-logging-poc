package com.logrite.poc.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UnderwritingAgent {
private static final Logger log = LoggerFactory.getLogger(UnderwritingAgent.class);

    private static final Logger logger =
            LoggerFactory.getLogger(
                    UnderwritingAgent.class
            );

    private final CustomerService customerService;

    public UnderwritingAgent(
            CustomerService customerService) {
			log.debug(">>> Entering UnderwritingAgent(customerService={})", customerService);
			log.debug("<<< Exiting UnderwritingAgent(customerService={})", customerService);
			log.debug("UnderwritingAgent(customerService={}): customerService → {}", customerService, customerService);

        this.customerService = customerService;
    }

    public String underwrite(
            String customerId,
            double loanAmount) {
			log.debug(">>> Entering underwrite(customerId={},loanAmount={})", customerId, loanAmount);

        logger.info(
                "Starting AI underwriting for customer {}",
                customerId
        );

        /*
         * AI agent retrieves customer information.
         */
        Map<String, Object> customer =
                customerService.getCustomer(
                        customerId
                );

        logger.info(
                "Customer information retrieved for AI underwriting"
        );

        /*
         * Simulated AI decision.
         */
        boolean approved =
                loanAmount <= 100000;

        String decision =
                approved
                        ? "APPROVED"
                        : "REJECTED";

        logger.info(
                "AI underwriting completed with decision {}",
                decision
        );

		log.debug("<<< Exiting underwrite(customerId={},loanAmount={})", customerId, loanAmount);
        return "AI DECISION: " + decision;
    }
}
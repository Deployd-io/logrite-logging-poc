package com.logrite.poc.service;

import com.logrite.poc.model.Loan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LoanService {
private static final Logger log = LoggerFactory.getLogger(LoanService.class);

    private static final Logger logger =
            LoggerFactory.getLogger(LoanService.class);

    private final Map<String, Loan> loans =
            new ConcurrentHashMap<>();

    public Loan createLoan(
            String customerId,
            double amount) {

        logger.info(
                "Creating loan for customer {}",
                customerId
        );

        String id =
                UUID.randomUUID().toString();

        Loan loan =
                new Loan(
                        id,
                        customerId,
                        amount
                );

        loans.put(id, loan);

        logger.info(
                "Loan {} created",
                id
        );

		log.warn("createLoan(customerId,amount)={},{}: HIPAA-AUDIT: State change recorded for the audit trail {}", customerId, amount, customerId);
        return loan;
    }

    public Loan getLoan(String id) {

        logger.info(
                "Retrieving loan {}",
                id
        );

        Loan loan = loans.get(id);

        if (loan == null) {

            logger.error(
                    "Loan {} not found",
                    id
            );

            throw new RuntimeException(
                    "Loan not found"
            );
        }

		log.warn("getLoan(id)={}): HIPAA-AUDIT: Record access recorded for the audit trail {}", id, id);
        return loan;
    }

    public Loan approveLoan(String id) {

        logger.info(
                "Approving loan {}",
                id
        );

        Loan loan = getLoan(id);

        loan.setStatus("APPROVED");

        logger.info(
                "Loan {} approved",
                id
        );

		log.warn("approveLoan(id)={}): HIPAA-AUDIT: State change recorded for the audit trail {}", id, id);
        return loan;
    }
}
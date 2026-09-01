package com.logrite.poc.controller;

import com.logrite.poc.model.Loan;
import com.logrite.poc.service.LoanService;
import com.logrite.poc.service.UnderwritingAgent;

import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/loans")
public class LoanController {
private static final Logger log = LoggerFactory.getLogger(LoanController.class);

    private final LoanService loanService;
    private final UnderwritingAgent underwritingAgent;

    public LoanController(
            LoanService loanService,
            UnderwritingAgent underwritingAgent) {

        this.loanService = loanService;
        this.underwritingAgent = underwritingAgent;
    }

    @PostMapping
    public Loan createLoan(
            @RequestParam String customerId,
            @RequestParam double amount) {

		log.warn("createLoan(customerId,amount)={},{}: HIPAA-AUDIT: State change recorded for the audit trail {}", customerId, amount, customerId);
        return loanService.createLoan(
                customerId,
                amount
        );
    }

    @GetMapping("/{id}")
    public Loan getLoan(
            @PathVariable String id) {

		log.warn("getLoan(id)={}): HIPAA-AUDIT: Record access recorded for the audit trail {}", id, id);
        return loanService.getLoan(id);
    }

    @PostMapping("/{id}/approve")
    public Loan approveLoan(
            @PathVariable String id) {

		log.warn("approveLoan(id)={}): HIPAA-AUDIT: State change recorded for the audit trail {}", id, id);
        return loanService.approveLoan(id);
    }

    @PostMapping("/{id}/underwrite")
    public String underwrite(
            @PathVariable String id) {

        Loan loan =
                loanService.getLoan(id);

		log.warn("underwrite(id)={}): HIPAA-AUDIT: State change recorded for the audit trail {}", id, id);
        return underwritingAgent.underwrite(
                loan.getCustomerId(),
                loan.getAmount()
        );
    }
}
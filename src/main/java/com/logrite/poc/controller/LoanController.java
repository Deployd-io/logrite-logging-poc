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
			log.debug(">>> Entering LoanController(loanService={},underwritingAgent={})", loanService, underwritingAgent);

        this.loanService = loanService;
        this.underwritingAgent = underwritingAgent;
		log.debug("<<< Exiting LoanController(loanService={},underwritingAgent={})", loanService, underwritingAgent);
    }

    @PostMapping
    public Loan createLoan(
            @RequestParam String customerId,
            @RequestParam double amount) {
			log.debug(">>> Entering createLoan(customerId={},amount={})", customerId, amount);

		log.debug("<<< Exiting createLoan(customerId={},amount={})", customerId, amount);
        return loanService.createLoan(
                customerId,
                amount
        );
    }

    @GetMapping("/{id}")
    public Loan getLoan(
            @PathVariable String id) {
			log.debug(">>> Entering getLoan(id={})", id);

		log.debug("<<< Exiting getLoan(id={})", id);
        return loanService.getLoan(id);
    }

    @PostMapping("/{id}/approve")
    public Loan approveLoan(
            @PathVariable String id) {
			log.debug(">>> Entering approveLoan(id={})", id);

		log.debug("<<< Exiting approveLoan(id={})", id);
        return loanService.approveLoan(id);
    }

    @PostMapping("/{id}/underwrite")
    public String underwrite(
            @PathVariable String id) {
			log.debug(">>> Entering underwrite(id={})", id);

        Loan loan =
                loanService.getLoan(id);

		log.debug("<<< Exiting underwrite(id={})", id);
        return underwritingAgent.underwrite(
                loan.getCustomerId(),
                loan.getAmount()
        );
    }
}
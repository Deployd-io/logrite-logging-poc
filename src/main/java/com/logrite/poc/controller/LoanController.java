package com.logrite.poc.controller;

import com.logrite.poc.model.Loan;
import com.logrite.poc.service.LoanService;
import com.logrite.poc.service.UnderwritingAgent;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanController {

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

        return loanService.createLoan(
                customerId,
                amount
        );
    }

    @GetMapping("/{id}")
    public Loan getLoan(
            @PathVariable String id) {

        return loanService.getLoan(id);
    }

    @PostMapping("/{id}/approve")
    public Loan approveLoan(
            @PathVariable String id) {

        return loanService.approveLoan(id);
    }

    @PostMapping("/{id}/underwrite")
    public String underwrite(
            @PathVariable String id) {

        Loan loan =
                loanService.getLoan(id);

        return underwritingAgent.underwrite(
                loan.getCustomerId(),
                loan.getAmount()
        );
    }
}
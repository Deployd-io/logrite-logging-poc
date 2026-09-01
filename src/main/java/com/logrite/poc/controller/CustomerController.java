package com.logrite.poc.controller;

import com.logrite.poc.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/customers")
public class CustomerController {
private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    private final CustomerService customerService;

    public CustomerController(
            CustomerService customerService) {

        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getCustomer(
            @PathVariable String id) {

		log.warn("getCustomer(id)={}): HIPAA-AUDIT: Record access recorded for the audit trail {}", id, id);
        return customerService.getCustomer(id);
    }
}
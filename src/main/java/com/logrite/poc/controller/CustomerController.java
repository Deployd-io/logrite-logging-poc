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
			log.debug(">>> Entering CustomerController(customerService={})", customerService);
			log.debug("<<< Exiting CustomerController(customerService={})", customerService);
			log.debug("CustomerController(customerService={}): customerService → {}", customerService, customerService);

        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getCustomer(
            @PathVariable String id) {
			log.debug(">>> Entering getCustomer(id={})", id);

		log.debug("<<< Exiting getCustomer(id={})", id);
        return customerService.getCustomer(id);
    }
}
package com.logrite.poc.controller;

import com.logrite.poc.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(
            CustomerService customerService) {

        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getCustomer(
            @PathVariable String id) {

        return customerService.getCustomer(id);
    }
}
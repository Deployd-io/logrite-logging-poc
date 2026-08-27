package com.logrite.poc.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private static final Logger logger =
            LoggerFactory.getLogger(AdminController.class);

    @DeleteMapping("/customers/{id}")
    public String deleteCustomer(
            @PathVariable String id) {

        logger.info(
                "Deleting customer {}",
                id
        );

        return "Customer " + id +
                " deleted";
    }

    @GetMapping("/export")
    public String exportCustomers(
            @RequestParam int count) {

        logger.info(
                "Exporting {} customer records",
                count
        );

        return "Exported " +
                count +
                " customer records";
    }
}
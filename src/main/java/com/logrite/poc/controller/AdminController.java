package com.logrite.poc.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {
private static final Logger log = LoggerFactory.getLogger(AdminController.class);

    private static final Logger logger =
            LoggerFactory.getLogger(AdminController.class);

    @DeleteMapping("/customers/{id}")
    public String deleteCustomer(
            @PathVariable String id) {
			log.debug(">>> Entering deleteCustomer(id={})", id);

        logger.info(
                "Deleting customer {}",
                id
        );

		log.debug("<<< Exiting deleteCustomer(id={})", id);
        return "Customer " + id +
                " deleted";
    }

    @GetMapping("/export")
    public String exportCustomers(
            @RequestParam int count) {
			log.debug(">>> Entering exportCustomers(count={})", count);

        logger.info(
                "Exporting {} customer records",
                count
        );

		log.debug("<<< Exiting exportCustomers(count={})", count);
        return "Exported " +
                count +
                " customer records";
    }
}
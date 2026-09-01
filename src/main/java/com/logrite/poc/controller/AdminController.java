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

        logger.info(
                "Deleting customer {}",
                id
        );

		log.warn("deleteCustomer(id)={}): HIPAA-AUDIT: State change recorded for the audit trail {}", id, id);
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

		log.warn("exportCustomers(count)={}): HIPAA-AUDIT: Outbound notification recorded for the audit trail", count);
        return "Exported " +
                count +
                " customer records";
    }
}
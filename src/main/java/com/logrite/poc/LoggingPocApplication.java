package com.logrite.poc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class LoggingPocApplication {
private static final Logger log = LoggerFactory.getLogger(LoggingPocApplication.class);

	public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
		SpringApplication.run(LoggingPocApplication.class, args);
		log.debug("<<< Exiting main(args={})", args);
	}

}

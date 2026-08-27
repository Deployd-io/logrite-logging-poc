package com.logrite.poc.service;

import com.logrite.poc.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private static final Logger logger =
            LoggerFactory.getLogger(AuthService.class);

    public User login(
            String username,
            String password) {
			log.debug(">>> Entering login(username={},password=<redacted>)", username);

        logger.info(
                "Login attempt for user {}",
                username
        );

        if ("john".equals(username)
                && "password".equals(password)) {

            logger.info(
                    "User {} authenticated",
                    username
            );

            return new User(
                    "U100",
                    username,
                    "LOAN_OFFICER"
            );
        }

        logger.warn(
                "Authentication failed for user {}",
                username
        );

		log.warn("Throwing RuntimeException from login(username={},password=<redacted>)", username);
		log.debug("<<< Exiting login(username={},password=<redacted>)", username);
        throw new RuntimeException(
                "Invalid username or password"
        );
    }
}
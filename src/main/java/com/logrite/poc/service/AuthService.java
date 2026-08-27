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

			log.info("login(username,password)={},<redacted>: SOC2-AUDIT [CC6.1]: Authentication operation completed for user {}", username, username);
			log.warn("login(username,password)={},<redacted>: SOC2-AUDIT [CC6.1]: Password reset operation performed for user {}", username, username);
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
		log.warn("login(username,password)={},<redacted>: SOC2-AUDIT [CC7.3]: Security incident detected", username);

        throw new RuntimeException(
                "Invalid username or password"
        );
    }
}
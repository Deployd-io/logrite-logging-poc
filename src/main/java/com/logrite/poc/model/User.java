package com.logrite.poc.model;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class User {
private static final Logger log = LoggerFactory.getLogger(User.class);

    private String id;
    private String username;
    private String role;

    public User(
            String id,
            String username,
            String role) {

		log.debug(">>> Entering User(id={},username={},role={})", id, username, role);
        this.id = id;
        this.username = username;
        this.role = role;
		log.debug("User(id={},username={},role={}): this.id → {}", id, username, role, this.id);
    }

    public String getId() {
		log.debug(">>> Entering getId()");
        return id;
    }

    public String getUsername() {
		log.debug(">>> Entering getUsername()");
		log.debug("<<< Exiting getUsername()");
        return username;
    }

    public String getRole() {
		log.debug(">>> Entering getRole()");
		log.debug("<<< Exiting getRole()");
        return role;
    }
}
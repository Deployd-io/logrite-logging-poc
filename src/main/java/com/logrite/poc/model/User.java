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

        this.id = id;
        this.username = username;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
		log.warn("getRole()=null): SOC2-AUDIT [CC6.2]: Access control modification completed");
        return role;
    }
}
package com.tushar.prmclient.context;

public class LoggedInUser {

    private final Long id;
    private final String fullName;
    private final String role;

    public LoggedInUser(Long id, String fullName, String role) {
        this.id = id;
        this.fullName = fullName;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }
}

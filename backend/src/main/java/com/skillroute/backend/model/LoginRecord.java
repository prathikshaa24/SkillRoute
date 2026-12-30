package com.skillroute.backend.model;

public class LoginRecord {
    private String email;
    private String password;

    public LoginRecord(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
}

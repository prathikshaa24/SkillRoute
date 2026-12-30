package com.skillroute.backend.model;

public class TechbeeStatus {
    private String employeeID;
    private String name;
    private String email;
    private String status;

    public TechbeeStatus(String employeeID, String name, String email, String status) {
        this.employeeID = employeeID;
        this.name = name;
        this.email = email;
        this.status = status;
    }

    public String getEmployeeID() { return employeeID; }
    public void setEmployeeID(String employeeID) { this.employeeID = employeeID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

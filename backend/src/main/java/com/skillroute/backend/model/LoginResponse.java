package com.skillroute.backend.model;

import java.util.List;

public class LoginResponse {
    private String status;
    private String role;
    private String name;
    private int experience;
    private String projectStatus;
    private List<String> skills;
    private String employeeID; // ✅ New field added

    // ✅ Constructor for TechBee users (with full profile)
    public LoginResponse(String status, String role, String name, int experience, String projectStatus, List<String> skills, String employeeID) {
        this.status = status;
        this.role = role;
        this.name = name;
        this.experience = experience;
        this.projectStatus = projectStatus;
        this.skills = skills;
        this.employeeID = employeeID;
    }

    // ✅ Constructor for Admin (minimal info)
    public LoginResponse(String status, String role) {
        this.status = status;
        this.role = role;
        this.name = null;
        this.experience = 0;
        this.projectStatus = null;
        this.skills = null;
        this.employeeID = null;
    }

    // Getters
    public String getStatus() {
        return status;
    }

    public String getRole() {
        return role;
    }

    public String getName() {
        return name;
    }

    public int getExperience() {
        return experience;
    }

    public String getProjectStatus() {
        return projectStatus;
    }

    public List<String> getSkills() {
        return skills;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    @Override
    public String toString() {
        return "LoginResponse{" +
                "status='" + status + '\'' +
                ", role='" + role + '\'' +
                ", name='" + name + '\'' +
                ", experience=" + experience +
                ", projectStatus='" + projectStatus + '\'' +
                ", skills=" + skills +
                ", employeeID='" + employeeID + '\'' +
                '}';
    }
}

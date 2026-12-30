package com.skillroute.backend.model;

import java.util.List;

public class UserProfile {
    private String employeeID;     // ⬅️ New field
    private String name;
    private String email;
    private int experience;
    private String projectStatus;
    private String projectID;
    private List<String> skills;

    public UserProfile(String employeeID, String name, String email, int experience,
                       String projectStatus, String projectID, List<String> skills) {
        this.employeeID = employeeID;
        this.name = name;
        this.email = email;
        this.experience = experience;
        this.projectStatus = projectStatus;
        this.projectID = projectID;
        this.skills = skills;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getExperience() {
        return experience;
    }

    public String getProjectStatus() {
        return projectStatus;
    }

    public String getProjectID() {
        return projectID;
    }

    public List<String> getSkills() {
        return skills;
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "employeeID='" + employeeID + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", experience=" + experience +
                ", projectStatus='" + projectStatus + '\'' +
                ", projectID='" + projectID + '\'' +
                ", skills=" + skills +
                '}';
    }
}

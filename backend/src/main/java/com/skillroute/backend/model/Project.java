package com.skillroute.backend.model;

import java.util.List;

public class Project {
    private String code;
    private String name;
    private String category;
    private String spocName;
    private String spocEmail;
    private List<String> requiredSkills;
    private String experienceRequired;
    private String availability;
    private int vacancies;

    public Project(String code, String name, String category, String spocName, String spocEmail,
                   List<String> requiredSkills, String experienceRequired, String availability, int vacancies) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.spocName = spocName;
        this.spocEmail = spocEmail;
        this.requiredSkills = requiredSkills;
        this.experienceRequired = experienceRequired;
        this.availability = availability;
        this.vacancies = vacancies;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getSpocName() { return spocName; }
    public String getSpocEmail() { return spocEmail; }
    public List<String> getRequiredSkills() { return requiredSkills; }
    public String getExperienceRequired() { return experienceRequired; }
    public String getAvailability() { return availability; }
    public int getVacancies() { return vacancies; }

    @Override
    public String toString() {
        return "Project{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", spocName='" + spocName + '\'' +
                ", spocEmail='" + spocEmail + '\'' +
                ", requiredSkills=" + requiredSkills +
                ", experienceRequired='" + experienceRequired + '\'' +
                ", availability='" + availability + '\'' +
                ", vacancies=" + vacancies +
                '}';
    }
}

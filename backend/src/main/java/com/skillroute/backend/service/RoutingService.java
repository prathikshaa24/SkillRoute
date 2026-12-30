package com.skillroute.backend.service;

import com.skillroute.backend.model.UserProfile;
import com.skillroute.backend.model.Project;
import com.skillroute.backend.utils.UserProfileReader;
import com.skillroute.backend.utils.ProjectReader;
import com.skillroute.backend.utils.ExcelWriterService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RoutingService {

    private final UserProfileReader userReader;
    private final ProjectReader projectReader;
    private final ExcelWriterService excelWriter;

    public RoutingService(UserProfileReader userReader, ProjectReader projectReader, ExcelWriterService excelWriter) {
        this.userReader = userReader;
        this.projectReader = projectReader;
        this.excelWriter = excelWriter;
    }

    public List<Map<String, Object>> getBenchWithMatches() {
        List<UserProfile> users = userReader.readUserProfiles();
        List<Project> projects = projectReader.readProjects();
        List<Map<String, Object>> matchedBenchList = new ArrayList<>();

        for (UserProfile user : users) {
            if (!"Bench".equalsIgnoreCase(user.getProjectStatus())) continue;

            List<String> userSkills = user.getSkills();
            List<String> matchedProjects = projects.stream()
                    .filter(p -> p.getAvailability().equalsIgnoreCase("open") && p.getVacancies() > 0)
                    .filter(p -> !Collections.disjoint(p.getRequiredSkills(), userSkills))
                    .map(Project::getCode)
                    .collect(Collectors.toList());

            Map<String, Object> userData = new HashMap<>();
            userData.put("employeeID", user.getEmployeeID());
            userData.put("name", user.getName());
            userData.put("email", user.getEmail());
            userData.put("skills", userSkills);
            userData.put("matchedProjects", matchedProjects);

            matchedBenchList.add(userData);
        }

        return matchedBenchList;
    }

    public List<Map<String, String>> getActiveAssignments() {
        List<UserProfile> users = userReader.readUserProfiles();
        List<Project> projects = projectReader.readProjects();

        Map<String, String> projectDescriptions = new HashMap<>();
        for (Project p : projects) {
            projectDescriptions.put(p.getCode(), p.getName());
        }

        return users.stream()
                .filter(u -> "Active".equalsIgnoreCase(u.getProjectStatus()))
                .map(u -> {
                    String description = projectDescriptions.getOrDefault(u.getProjectID(), "Unknown Project");
                    return Map.of(
                            "employeeID", u.getEmployeeID(),
                            "name", u.getName(),
                            "email", u.getEmail(),
                            "projectID", u.getProjectID(),
                            "description", description
                    );
                })
                .collect(Collectors.toList());
    }

    public boolean addSkill(String employeeID, String newSkill) {
        System.out.println("📥 Received skill add request: " + employeeID + " → " + newSkill);

        List<UserProfile> users = userReader.readUserProfiles();

        for (UserProfile user : users) {
            if (user.getEmployeeID().equalsIgnoreCase(employeeID)) {
                List<String> skills = user.getSkills();
                if (!skills.contains(newSkill) && skills.size() < 10) {
                    skills.add(newSkill);
                    return excelWriter.updateUserSkills(employeeID, skills);
                }
            }
        }

        System.out.println("Adding skill: " + newSkill + " for " + employeeID);
        return false;
    }

    public boolean deleteSkill(String employeeID, String skillToRemove) {
        return excelWriter.deleteSkillAndShiftLeft(employeeID, skillToRemove);
    }

    public List<Map<String, Object>> getProjectsForUser(String employeeID) {
        List<UserProfile> users = userReader.readUserProfiles();
        List<Project> allProjects = projectReader.readProjects();

        for (UserProfile user : users) {
            if (user.getEmployeeID().equalsIgnoreCase(employeeID)) {

                if ("Active".equalsIgnoreCase(user.getProjectStatus().trim())) {
                    return allProjects.stream()
                            .filter(p -> p.getCode().equalsIgnoreCase(user.getProjectID().trim()))
                            .map(p -> {
                                Map<String, Object> projectMap = new HashMap<>();
                                projectMap.put("code", p.getCode());
                                projectMap.put("name", p.getName());
                                projectMap.put("category", p.getCategory());
                                projectMap.put("spocName", p.getSpocName());
                                projectMap.put("spocEmail", p.getSpocEmail());
                                return projectMap;
                            })
                            .collect(Collectors.toList());
                }

                if ("Bench".equalsIgnoreCase(user.getProjectStatus())) {
                    return allProjects.stream()
                            .filter(p -> p.getAvailability().equalsIgnoreCase("open") && p.getVacancies() > 0)
                            .filter(p -> !Collections.disjoint(user.getSkills(), p.getRequiredSkills()))
                            .map(p -> {
                                Map<String, Object> projectMap = new HashMap<>();
                                projectMap.put("code", p.getCode());
                                projectMap.put("category", p.getCategory());
                                projectMap.put("spocName", p.getSpocName());
                                projectMap.put("spocEmail", p.getSpocEmail());
                                projectMap.put("requiredSkills", p.getRequiredSkills());
                                projectMap.put("experienceRequired", p.getExperienceRequired());
                                projectMap.put("availability", p.getAvailability());
                                projectMap.put("vacancies", p.getVacancies());
                                return projectMap;
                            })
                            .collect(Collectors.toList());
                }
            }
        }

        return new ArrayList<>();
    }

    public List<Project> getOpenProjects() {
        return projectReader.readProjects().stream()
                .filter(p -> "open".equalsIgnoreCase(p.getAvailability()))
                .collect(Collectors.toList());
    }
}

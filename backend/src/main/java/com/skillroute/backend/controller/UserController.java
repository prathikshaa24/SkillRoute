package com.skillroute.backend.controller;

import com.skillroute.backend.service.RoutingService;
import com.skillroute.backend.utils.ExcelWriterService;
import com.skillroute.backend.utils.UserProfileReader;
import com.skillroute.backend.model.UserProfile;
import com.skillroute.backend.model.Project;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import jakarta.annotation.PostConstruct;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

    private final RoutingService routingService;
    private final ExcelWriterService excelWriter;
    private final UserProfileReader userProfileReader;

    public UserController(
            RoutingService routingService,
            ExcelWriterService excelWriter,
            UserProfileReader userProfileReader
    ) {
        this.routingService = routingService;
        this.excelWriter = excelWriter;
        this.userProfileReader = userProfileReader;
        System.out.println("🛰️ UserController constructor triggered");
    }

    @PostConstruct
    public void init() {
        System.out.println("🚀 UserController initialized!");
    }

    // ✅ Refresh user profile for Angular
    @GetMapping("/user/profile/{employeeID}")
    public ResponseEntity<UserProfile> getUserProfile(@PathVariable String employeeID) {
        try {
            List<UserProfile> profiles = userProfileReader.readUserProfiles();
            for (UserProfile profile : profiles) {
                if (profile.getEmployeeID().equalsIgnoreCase(employeeID)) {
                    return ResponseEntity.ok(profile);
                }
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/user/skill/add")
    public ResponseEntity<Map<String, String>> addSkill(@RequestBody Map<String, String> payload) {
        String employeeID = payload.get("employeeID");
        String newSkill = payload.get("skill");

        System.out.println("📥 Skill add request: " + employeeID + " → " + newSkill);

        boolean success = routingService.addSkill(employeeID, newSkill);
        Map<String, String> response = Map.of(
                "status", success ? "success" : "error",
                "message", success ? "Skill added" : "Skill not added"
        );

        return ResponseEntity.status(success ? HttpStatus.OK : HttpStatus.BAD_REQUEST).body(response);
    }

    @PostMapping("/user/skill/delete")
    public ResponseEntity<Map<String, String>> deleteSkill(@RequestBody Map<String, String> payload) {
        String employeeID = payload.get("employeeID");
        String skill = payload.get("skill");

        System.out.println("🗑️ Delete request: " + employeeID + " → " + skill);

        boolean success = routingService.deleteSkill(employeeID, skill);
        Map<String, String> response = Map.of(
                "status", success ? "success" : "error",
                "message", success ? "Skill deleted" : "Skill delete failed"
        );

        return ResponseEntity.status(success ? HttpStatus.OK : HttpStatus.BAD_REQUEST).body(response);
    }

    @PostMapping("/manual-skill-write")
    public ResponseEntity<Map<String, String>> overwriteSkills(@RequestBody Map<String, Object> payload) {
        String employeeID = (String) payload.get("employeeID");
        List<String> skills = (List<String>) payload.get("skills");

        System.out.println("🧪 Manual write: " + employeeID + " → " + skills);

        boolean success = excelWriter.writeSkillsDirectly(employeeID, skills);
        Map<String, String> response = Map.of(
                "status", success ? "success" : "error",
                "message", success ? "Skill write passed!" : "Skill write failed"
        );

        return ResponseEntity.status(success ? HttpStatus.OK : HttpStatus.BAD_REQUEST).body(response);
    }

    @PostMapping("/test-skill-add")
    public ResponseEntity<Map<String, String>> testSkillAdd(@RequestBody Map<String, Object> payload) {
        System.out.println("🧪 TEST triggered");
        System.out.println("📦 Payload: " + payload);

        String employeeID = (String) payload.get("employeeID");
        Object skillsRaw = payload.get("skills");

        if (!(skillsRaw instanceof List<?>)) {
            System.err.println("❌ 'skills' is not a list: " + skillsRaw.getClass());
            Map<String, String> errorResponse = Map.of(
                    "status", "error",
                    "message", "Invalid skills format"
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }

        @SuppressWarnings("unchecked")
        List<String> skills = ((List<Object>) skillsRaw).stream()
                .map(Object::toString)
                .toList();

        boolean success = excelWriter.writeSkillsDirectly(employeeID, skills);
        Map<String, String> response = Map.of(
                "status", success ? "success" : "error",
                "message", success ? "Skill write passed!" : "Skill write failed"
        );

        return ResponseEntity.status(success ? HttpStatus.OK : HttpStatus.BAD_REQUEST).body(response);
    }

    @GetMapping("/bench-matches")
    public List<Map<String, Object>> getBenchWithMatches() {
        return routingService.getBenchWithMatches();
    }

    @GetMapping("/active-assignments")
    public List<Map<String, String>> getActiveAssignments() {
        return routingService.getActiveAssignments();
    }

    @GetMapping("/user/project-details/{employeeID}")
    public ResponseEntity<List<Map<String, Object>>> getProjectDetails(@PathVariable String employeeID) {
        System.out.println("📦 Project details request: " + employeeID);
        return ResponseEntity.ok(routingService.getProjectsForUser(employeeID));
    }

    @GetMapping("/ping")
    public String ping() {
        System.out.println("🔔 Ping route hit");
        return "UserController is alive!";
    }

    @GetMapping("/projects/open")
    public ResponseEntity<List<Project>> getOpenProjects() {
        return ResponseEntity.ok(routingService.getOpenProjects());
    }
}

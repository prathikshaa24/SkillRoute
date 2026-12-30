package com.skillroute.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import com.skillroute.backend.model.UserProfile;
import com.skillroute.backend.utils.UserProfileReader;
import com.skillroute.backend.model.TechbeeStatus;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    @Autowired
    private UserProfileReader userProfileReader;

    @GetMapping("/techbee/stats")
    public Map<String, Integer> getTechBeeStats() {
        List<UserProfile> profiles = userProfileReader.readUserProfiles();

        int total = profiles.size();

        int inProject = (int) profiles.stream()
                .filter(p -> "Active".equalsIgnoreCase(
                        Optional.ofNullable(p.getProjectStatus()).orElse("").trim()))
                .count();

        int inBench = (int) profiles.stream()
                .filter(p -> "Bench".equalsIgnoreCase(
                        Optional.ofNullable(p.getProjectStatus()).orElse("").trim()))
                .count();

        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", total);
        stats.put("inProject", inProject);
        stats.put("inBench", inBench);

        System.out.println("📦 Admin stats loaded: " + stats);
        return stats;
    }

    @GetMapping("/techbees/status")
    public List<TechbeeStatus> getAllTechbeeStatus() {
        List<UserProfile> profiles = userProfileReader.readUserProfiles();

        return profiles.stream()
                .map(profile -> new TechbeeStatus(
                        profile.getEmployeeID(),   // ⬅️ Newly added field
                        profile.getName(),
                        profile.getEmail(),
                        (profile.getProjectStatus() == null || profile.getProjectStatus().isBlank())
                                ? "Bench"
                                : profile.getProjectStatus()
                ))
                .toList();
    }
}

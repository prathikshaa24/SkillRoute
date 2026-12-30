package com.skillroute.backend.service;

import com.skillroute.backend.model.LoginRecord;
import com.skillroute.backend.model.LoginRequest;
import com.skillroute.backend.model.LoginResponse;
import com.skillroute.backend.model.UserProfile;
import com.skillroute.backend.utils.ExcelReader;
import com.skillroute.backend.utils.UserProfileReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final ExcelReader excelReader;
    private final UserProfileReader userProfileReader;

    @Autowired
    public LoginService(ExcelReader excelReader, UserProfileReader userProfileReader) {
        this.excelReader = excelReader;
        this.userProfileReader = userProfileReader;
    }

    public LoginResponse validateLogin(LoginRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();
        String role = request.getRole();

        // ✅ Admin login
        if ("admin".equalsIgnoreCase(role)) {
            if ("admin@skillroute.com".equalsIgnoreCase(username) && "Admin123".equals(password)) {
                return new LoginResponse("success", "admin");
            }
            return new LoginResponse("fail", "Invalid admin credentials");
        }

        // ✅ TechBee user login via Excel
        if ("user".equalsIgnoreCase(role)) {
            try {
                for (LoginRecord record : excelReader.readLoginData()) {
                    if (record.getEmail().equalsIgnoreCase(username) &&
                            record.getPassword().equals(password)) {

                        // Match user profile by email
                        UserProfile profile = userProfileReader.readUserProfiles().stream()
                                .filter(p -> p.getEmail().equalsIgnoreCase(username))
                                .findFirst()
                                .orElse(null);

                        if (profile != null) {
                            return new LoginResponse(
                                    "success",
                                    "user",
                                    profile.getName(),
                                    profile.getExperience(),
                                    profile.getProjectStatus(),
                                    profile.getSkills(),
                                    profile.getEmployeeID() // ✅ NEW: pass employee ID
                            );
                        } else {
                            return new LoginResponse(
                                    "fail",
                                    "User profile not found",
                                    null, 0, null, null,
                                    null // ✅ added for employee ID param
                            );
                        }
                    }
                }

                return new LoginResponse(
                        "fail",
                        "Invalid user credentials",
                        null, 0, null, null,
                        null // ✅ added for employee ID param
                );
            } catch (Exception e) {
                e.printStackTrace();
                return new LoginResponse(
                        "error",
                        "Server error: " + e.getMessage(),
                        null, 0, null, null,
                        null // ✅ added for employee ID param
                );
            }
        }

        return new LoginResponse(
                "fail",
                "Invalid role",
                null, 0, null, null,
                null // ✅ added for employee ID param
        );
    }
}

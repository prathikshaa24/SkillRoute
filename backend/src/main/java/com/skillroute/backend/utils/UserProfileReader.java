package com.skillroute.backend.utils;

import com.skillroute.backend.model.UserProfile;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class UserProfileReader {

    public List<UserProfile> readUserProfiles() {
        List<UserProfile> profiles = new ArrayList<>();

        try (InputStream is = getClass().getResourceAsStream("/excel/SkillRoute_data.xlsx")) {
            if (is == null) {
                throw new RuntimeException("SkillRoute_data.xlsx not found in /resources/excel/");
            }

            Workbook workbook = new XSSFWorkbook(is);
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header row

                try {
                    String employeeID = getCellAsString(row.getCell(0));
                    String name = getCellAsString(row.getCell(1));
                    String email = getCellAsString(row.getCell(2));
                    int experience = (int) row.getCell(3).getNumericCellValue();
                    String projectStatus = getCellAsString(row.getCell(4));
                    String projectId = getCellAsString(row.getCell(5));

                    List<String> skills = new ArrayList<>();
                    for (int i = 6; i <= 16; i++) { // Columns G to P
                        String skill = getCellAsString(row.getCell(i));
                        if (!skill.isBlank()) skills.add(skill);
                    }

                    profiles.add(new UserProfile(employeeID, name, email, experience, projectStatus, projectId, skills));

                } catch (Exception innerEx) {
                    System.err.println("⚠️ Skipping malformed row " + row.getRowNum() + ": " + innerEx.getMessage());
                }
            }

            workbook.close();

        } catch (Exception e) {
            throw new RuntimeException("Failed to read SkillRoute Excel file", e);
        }

        return profiles;
    }

    private String getCellAsString(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue()).trim();
            default -> "";
        };
    }
}

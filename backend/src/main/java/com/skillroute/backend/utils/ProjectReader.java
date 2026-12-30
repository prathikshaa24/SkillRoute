package com.skillroute.backend.utils;

import com.skillroute.backend.model.Project;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProjectReader {

    public List<Project> readProjects() {
        List<Project> projects = new ArrayList<>();

        try (InputStream is = getClass().getResourceAsStream("/excel/SkillRoute_projects.xlsx")) {
            if (is == null) {
                throw new RuntimeException("SkillRoute_projects.xlsx not found in /resources/excel/");
            }

            Workbook workbook = new XSSFWorkbook(is);
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header

                try {
                    String code = getCellValue(row.getCell(0));
                    String name = getCellValue(row.getCell(1));
                    String category = getCellValue(row.getCell(3));
                    String spocName = getCellValue(row.getCell(4));
                    String spocEmail = getCellValue(row.getCell(5));

                    // Read comma-separated skills from column 6
                    String skillRaw = getCellValue(row.getCell(6));
                    List<String> requiredSkills = new ArrayList<>();
                    if (!skillRaw.isBlank()) {
                        for (String s : skillRaw.split(",")) {
                            if (!s.trim().isEmpty()) requiredSkills.add(s.trim());
                        }
                    }

                    String experience = getCellValue(row.getCell(7));
                    String availability = getCellValue(row.getCell(8));
                    int vacancies = Integer.parseInt(getCellValue(row.getCell(9)));

                    projects.add(new Project(code, name, category, spocName, spocEmail,
                            requiredSkills, experience, availability, vacancies));

                } catch (Exception ex) {
                    System.err.println("⚠️ Skipping row " + row.getRowNum() + ": " + ex.getMessage());
                }
            }

            workbook.close();
            System.out.println("✅ Project data loaded: " + projects.size());

        } catch (Exception e) {
            throw new RuntimeException("Failed to load SkillRoute_projects.xlsx", e);
        }

        return projects;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue().trim();
    }
}

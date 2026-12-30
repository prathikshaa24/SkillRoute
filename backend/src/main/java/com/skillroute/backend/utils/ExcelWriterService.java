package com.skillroute.backend.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

import java.io.*;
import java.util.List;

@Service
public class ExcelWriterService {

    private final String filePath = "src/main/resources/excel/SkillRoute_data.xlsx";

    public boolean writeSkillsDirectly(String employeeID, List<String> skillsToWrite) {
        if (skillsToWrite == null || skillsToWrite.isEmpty()) {
            System.err.println("❌ No skills provided.");
            return false;
        }

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            boolean found = false;

            for (Row row : sheet) {
                Cell idCell = row.getCell(0);
                if (idCell == null) continue;

                String excelID = getCellAsString(idCell);
                System.out.println("🔍 Comparing: '" + excelID + "' with input: '" + employeeID + "'");

                if (employeeID.equalsIgnoreCase(excelID)) {
                    found = true;
                    System.out.println("✅ Match found at row " + row.getRowNum());

                    int skillColStart = 6;  // Column G (index 6)
                    int skillColEnd = 15;   // Column P (index 15)
                    int skillsWritten = 0;

                    // 🧠 Track existing skills to prevent duplicates
                    List<String> existingSkills = new java.util.ArrayList<>();
                    for (int i = skillColStart; i <= skillColEnd; i++) {
                        Cell skillCell = row.getCell(i, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                        String skill = getCellAsString(skillCell);
                        if (!skill.isEmpty()) existingSkills.add(skill);
                    }

                    for (String skill : skillsToWrite) {
                        if (existingSkills.contains(skill)) continue;
                        for (int i = skillColStart; i <= skillColEnd; i++) {
                            Cell cell = row.getCell(i, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                            if (getCellAsString(cell).isEmpty()) {
                                cell.setCellValue(skill);
                                existingSkills.add(skill);
                                skillsWritten++;
                                break; // break inner loop, try next skill
                            }
                        }
                        // Stop if we’ve filled all 10 slots
                        if (existingSkills.size() >= 10) break;
                    }

                    System.out.println("💾 Skills appended: " + skillsWritten);
                    break;
                }
            }

            if (!found) {
                System.err.println("❌ Employee ID '" + employeeID + "' not found in Excel.");
                return false;
            }

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
                System.out.println("✅ Excel saved successfully.");
            }

            return true;

        } catch (IOException e) {
            System.err.println("⚠️ Error writing to Excel: " + e.getMessage());
            return false;
        }
    }

    private String getCellAsString(Cell cell) {
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue()).trim(); // Convert double to long safely
            default -> "";
        };
    }

    public boolean updateUserSkills(String employeeID, List<String> skillsToWrite) {
        return writeSkillsDirectly(employeeID, skillsToWrite);
    }

    public boolean deleteSkillAndShiftLeft(String employeeID, String skillToDelete) {
        try (InputStream is = getClass().getResourceAsStream("/excel/SkillRoute_data.xlsx");
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            boolean foundAndUpdated = false;

            for (Row row : sheet) {
                Cell idCell = row.getCell(0);
                if (idCell != null && getCellAsString(idCell).equalsIgnoreCase(employeeID)) {

                    int start = 6, end = 16;
                    List<String> skills = new ArrayList<>();

                    for (int i = start; i <= end; i++) {
                        String val = getCellAsString(row.getCell(i, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
                        if (!val.isEmpty()) skills.add(val);
                    }

                    if (!skills.contains(skillToDelete)) return false;
                    if (skills.size() <= 4) return false;

                    skills.remove(skillToDelete);

                    for (int i = start; i <= end; i++) {
                        Cell cell = row.getCell(i, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                        int index = i - start;
                        if (index < skills.size()) {
                            cell.setCellValue(skills.get(index));
                        } else {
                            cell.setBlank();
                        }
                    }

                    foundAndUpdated = true;
                    break;
                }
            }

            if (!foundAndUpdated) return false;

            try (OutputStream os = new FileOutputStream("src/main/resources/excel/SkillRoute_data.xlsx")) {
                workbook.write(os);
            }
            workbook.close();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }



}

package com.skillroute.backend.utils;

import com.skillroute.backend.model.LoginRecord;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class ExcelReader {

    public List<LoginRecord> readLoginData() {
        List<LoginRecord> records = new ArrayList<>();

        InputStream is = getClass().getResourceAsStream("/excel/SkillRoute_login.xlsx");
        if (is == null) {
            throw new RuntimeException("Excel file not found in resources/excel/");
        }

        try (Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // skip header

                Cell emailCell = row.getCell(0);
                Cell passwordCell = row.getCell(1);

                if (emailCell == null || passwordCell == null) continue;

                String email = emailCell.getStringCellValue().trim();
                String password = passwordCell.getStringCellValue().trim();

                records.add(new LoginRecord(email, password));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return records;
    }
}

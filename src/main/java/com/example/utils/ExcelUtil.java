package com.example.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.*;

public class ExcelUtil {

    private static final String RESULT_PATH = "src/test/resources/testdata/test-result";

    private static final String LOGIN_PATH = "src/test/resources/testdata/login.xlsx";

    public static String[] readLogin() {
        try {
            Workbook wb = WorkbookFactory.create(new FileInputStream(LOGIN_PATH));
            Row r = wb.getSheetAt(0).getRow(1);
            return new String[]{r.getCell(0).toString(), r.getCell(1).toString()};
        } catch (Exception e) {
            throw new RuntimeException("Login excel okunamadı");
        }
    }
}

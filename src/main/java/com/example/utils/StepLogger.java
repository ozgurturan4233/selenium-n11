package com.example.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StepLogger {

    private static final String BASE_PATH = "src/test/resources/testdata/";
    private static final String FILE_NAME = "step-results  -- " + ExcelDateUtil.now() + ".xlsx";

    private static final String FULL_PATH = BASE_PATH + FILE_NAME;

    public static synchronized void logStep(String testName, String stepName, String status, String error) {

        try {
            Workbook wb;
            Sheet sheet;
            File file = new File(FULL_PATH);

            if (file.exists()) {
                wb = WorkbookFactory.create(new FileInputStream(file));
                sheet = wb.getSheetAt(0);
            } else {
                wb = WorkbookFactory.create(true);
                sheet = wb.createSheet("Results");

                Row h = sheet.createRow(0);
                h.createCell(0).setCellValue("Test Name");
                h.createCell(1).setCellValue("Step");
                h.createCell(2).setCellValue("Status");
                h.createCell(3).setCellValue("Error");
            }

            int rowNum = sheet.getLastRowNum() + 1;
            Row r = sheet.createRow(rowNum);

            r.createCell(0).setCellValue(testName);
            r.createCell(1).setCellValue(stepName);
            Cell statusCell = r.createCell(2);
            statusCell.setCellValue(status);

            CellStyle style =
                    status.equalsIgnoreCase("PASS")
                            ? createPassStyle(wb)
                            : createFailStyle(wb);

            statusCell.setCellStyle(style);

            r.createCell(3).setCellValue(error == null ? "" : error);

            FileOutputStream fos = new FileOutputStream(FULL_PATH);
            wb.write(fos);
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static class ExcelDateUtil{
        private static final String PATTERN =
                "MM-dd-yyyy HH-mm-ss";

        public static String now() {
            return new SimpleDateFormat(PATTERN)
                    .format(new Date());
        }
    }
    private static CellStyle createPassStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return style;
    }

    private static CellStyle createFailStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setFillForegroundColor(IndexedColors.ROSE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return style;
    }
}

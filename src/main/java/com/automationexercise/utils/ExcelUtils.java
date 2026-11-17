
package com.automationexercise.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

    /**
     * Reads Excel data from the specified sheet.
     * Skips the header row and completely empty rows.
     *
     * @param filePath  Excel file location
     * @param sheetName Name of the Excel sheet
     * @return Excel data in a two-dimensional Object array
     * @throws IOException if the file cannot be read
     */
    public static Object[][] getExcelData(
            String filePath, String sheetName) throws IOException {

        Path path = Path.of(filePath);

        // Validate Excel file
        if (!Files.exists(path)) {
            throw new IOException("Excel file not found: " + filePath);
        }

        if (!Files.isRegularFile(path)) {
            throw new IOException("Invalid Excel file path: " + filePath);
        }

        // Automatically closes the file and workbook
        try (FileInputStream file = new FileInputStream(path.toFile());
             Workbook workbook = WorkbookFactory.create(file)) {

            // Get the requested sheet
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName);
            }

            DataFormatter formatter = new DataFormatter();

            int firstRow = sheet.getFirstRowNum();
            int lastRow = sheet.getLastRowNum();

            // Store valid rows dynamically
            java.util.List<Object[]> data = new java.util.ArrayList<>();

            // Skip header row
            for (int i = firstRow + 1; i <= lastRow; i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                int lastCell = row.getLastCellNum();

                if (lastCell < 0) {
                    continue;
                }

                Object[] rowData = new Object[lastCell];
                boolean isEmptyRow = true;

                for (int j = 0; j < lastCell; j++) {

                    String cellValue = formatter.formatCellValue(
                            row.getCell(j));

                    rowData[j] = cellValue;

                    if (!cellValue.trim().isEmpty()) {
                        isEmptyRow = false;
                    }
                }

                // Skip completely empty rows
                if (!isEmptyRow) {
                    data.add(rowData);
                }
            }

            // Convert List into Object[][]
            return data.toArray(new Object[0][]);
        }
    }
}

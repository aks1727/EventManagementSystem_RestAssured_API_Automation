package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static Object[][] getExcelData(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[rowCount - 1][colCount];

            for (int i = 1; i < rowCount; i++) { // skip header
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = (row != null) ? row.getCell(j) : null;
                    if (cell == null) {
                        data[i - 1][j] = "";
                    } else {
                        cell.setCellType(CellType.STRING); // force as string
                        data[i - 1][j] = cell.getStringCellValue().trim();
                    }
                }
            }
            workbook.close();
            return data;

        } catch (IOException e) {
            e.printStackTrace();
            return new Object[0][0];
        }
    }
    public static Object[][] getColumns(String filePath, String sheetName, String[] columnNames) {
    
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheet(sheetName);
            Row headerRow = sheet.getRow(0);

            // Map column names to their indexes
            Map<String, Integer> columnIndexMap = new HashMap<>();
            for (Cell cell : headerRow) {
                columnIndexMap.put(cell.getStringCellValue().trim(), cell.getColumnIndex());
            }

            int rowCount = sheet.getPhysicalNumberOfRows() - 1; // excluding header
            Object[][] data = new Object[rowCount][columnNames.length];

            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < columnNames.length; j++) {
                    Integer colIndex = columnIndexMap.get(columnNames[j]);
                    if (colIndex != null) {
                        Cell cell = row.getCell(colIndex);
                        data[i - 1][j] = getCellValue(cell);
                    } else {
                        data[i - 1][j] = null; // Column not found
                    }
                }
            }
            return data;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static Object getCellValue(Cell cell) {
        if (cell == null) return null;
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString(); // or format date
                } else {
                    // Convert numeric to string without .0 if integer
                    double val = cell.getNumericCellValue();
                    if (val == Math.floor(val)) {
                        return String.valueOf((long) val);
                    } else {
                        return String.valueOf(val);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
    public static List<String> getRowData(String filePath, String sheetName, int rowNum) {
        List<String> rowData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet != null && rowNum >= 0 && rowNum < sheet.getPhysicalNumberOfRows()) {
                Row row = sheet.getRow(rowNum);
                if (row != null) {
                    for (Cell cell : row) {
                        cell.setCellType(CellType.STRING);
                        String value = cell.getStringCellValue().trim();
                        if (!value.isEmpty()) { // ignore blanks
                            rowData.add(value);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return rowData;
    }


}

package com.cucumber.Utilities;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;



public class ExcelHelper {


    public XSSFSheet getExcelSheetTabData(String filePath, String excelName, String sheetName) throws IOException {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);
            int lastColNum = sheet.getRow(0).getLastCellNum();
            DataFormatter dataFormatter = new DataFormatter();

            for (Row nextRow : sheet) {
                for (int colNum = 1; colNum < lastColNum; colNum++) {
                    Cell cell = nextRow.getCell(colNum, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    if (Objects.requireNonNull(cell.getCellType()) == CellType.BLANK) {
                        cell.setCellValue("");
                    } else if (Objects.requireNonNull(cell.getCellType()) == CellType.NUMERIC) {
                        String numericAsString = dataFormatter.formatCellValue(cell);
                        cell.setCellValue(numericAsString);
                    }

                }
            }

            workbook.close();
            fis.close();
            return sheet;
        } catch (IOException ex) {
            return null;
        }
    }
}





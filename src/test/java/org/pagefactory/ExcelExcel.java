package org.pagefactory;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelExcel {

    public static String getCellValue(String filePath,String sheetName, int rowIndex, int colIndex) throws IOException, InvalidFormatException {

        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);
        Row row = sh.getRow(rowIndex);
        Cell cell = row.getCell(colIndex);

        DataFormatter df = new DataFormatter();
        String value = df.formatCellValue(cell);

        ((FileInputStream) wb).close();
        fis.close();
        return value;
    }

    public static int getRowCount(String filePath, String sheetName) throws IOException, InvalidFormatException {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);
        int lastRow = sh.getLastRowNum();     // 0‑based
        ((FileInputStream) wb).close();
        fis.close();
        return lastRow;
    }
}

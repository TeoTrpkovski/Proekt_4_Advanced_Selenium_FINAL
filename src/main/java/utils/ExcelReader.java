package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    public static Object[][] getTestData(String filePath, String sheetName) {

        try {

            FileInputStream file =
                    new FileInputStream(new File(filePath));

            Workbook workbook =
                    WorkbookFactory.create(file);

            Sheet sheet =
                    workbook.getSheet(sheetName);

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

            List<Object[]> data = new ArrayList<>();

            for (int i = 1; i < rowCount; i++) {

                Row row = sheet.getRow(i);

                Object[] rowData = new Object[colCount];

                for (int j = 0; j < colCount; j++) {

                    Cell cell = row.getCell(j);

                    rowData[j] = cell.toString();
                }

                data.add(rowData);
            }

            workbook.close();

            return data.toArray(new Object[0][]);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new Object[0][0];
    }
}
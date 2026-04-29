package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtil {

    public static Object[][] getData() throws Exception {

        FileInputStream file =
                new FileInputStream(System.getProperty("user.dir")
                + "/src/test/resources/testdata/TestData.xlsx");

        Workbook book = WorkbookFactory.create(file);

        Sheet sheet = book.getSheet("Sheet1");

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rows - 1][cols];

        for (int i = 1; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                data[i - 1][j] =
                        sheet.getRow(i).getCell(j).toString();
            }
        }

        book.close();

        return data;
    }
}
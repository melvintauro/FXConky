package fxconky;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReadExcelColumns {
    public static void main(String[] args) {
        String filePath = "CURRENCY.xlsx";
        List<String[]> extractedData = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(3);

            for (Row row : sheet) {
                // Skip the header row (row 0) if needed
                if (row.getRowNum() == 0) continue;

                // Extract specific columns by index (0 = Column A, 2 = Column C)
                String colA = formatter.formatCellValue(row.getCell(1));
                String colC = formatter.formatCellValue(row.getCell(2));

                extractedData.add(new String[]{colA, colC});
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Print the copied data
        for (String[] rowData : extractedData) {
            System.out.println(Arrays.toString(rowData));
        }
    }
}

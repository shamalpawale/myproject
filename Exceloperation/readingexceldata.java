package Exceloperation;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class readingexceldata {
    public static void main(String args[]) throws IOException {
       Workbook workbook=new XSSFWorkbook();
       Sheet sheet=workbook.createSheet("Testdetails");
       Row row= sheet.createRow(0);
       Cell cell=row.createCell(0);
       cell.setCellValue("Govind");

        FileOutputStream fs=new FileOutputStream("C:\\Users\\spawale\\Documents\\TestData\\Testdata.xlsx");
        workbook.write(fs);
        fs.close();
        workbook.close();
    }
}


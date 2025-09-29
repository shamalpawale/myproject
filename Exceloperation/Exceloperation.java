package Exceloperation;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Exceloperation {
    public static void main(String[] args) throws IOException {
        //read the file from system
        FileInputStream Read=new FileInputStream("C:\\Users\\spawale\\Documents\\TestData\\Login.xlsx");
        //for xlsx file we use XSSFWorkbook method
        // creating workbook object
        Workbook workbook= new XSSFWorkbook(Read);
       Sheet sheet= workbook.getSheet("Sheet1");
       Row row=sheet.getRow(1);
       Cell cell=row.getCell(0);
       String Username =cell.getStringCellValue();
       String Password=sheet.getRow(1).getCell(1).getStringCellValue();
        System.out.println("Username:"+ Username +" " +"Password:"+Password);

        Read.close();
        workbook.close();

    }
}

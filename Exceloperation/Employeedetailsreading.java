package Exceloperation;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public record Employeedetailsreading() {
    public static void main(String args[]) throws IOException {
        FileInputStream fs =new FileInputStream("C:\\Users\\spawale\\Documents\\TestData\\EmployeeDetails.xlsx");
       Workbook workbook= WorkbookFactory.create(fs);
       Sheet sheet=workbook.getSheet("Employeedetails");
       //int row =sheet.getPhysicalNumberOfRows();
       int rowCount=sheet.getLastRowNum();
       for(int i=0;i<rowCount;i++){

           for(int j=0;j<sheet.getRow(i).getLastCellNum();j++){
               System.out.println(sheet.getRow(i).getCell(j).getStringCellValue());
           }
           System.out.println();
       }


       fs.close();
       workbook.close();



    }
}

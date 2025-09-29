package Exceloperation;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

public class readingdata {
    public static void main(String [] args) throws IOException, InterruptedException {
        FileInputStream fs=new FileInputStream("C:\\Users\\spawale\\Documents\\TestData\\Testdataaaaa.xlsx");
        Workbook wb=new XSSFWorkbook(fs);
        Sheet sheet=wb.getSheet("Sheet1");
        Row row=sheet.getRow(1);
        Cell cell= row.getCell(1);
        String url=cell.getStringCellValue();
        String username=sheet.getRow(1).getCell(2).getStringCellValue();
        String password=sheet.getRow(1).getCell(3).getStringCellValue();
        System.out.println("Url of page" +url);
        System.out.println("Username of page" +username);
        System.out.println("Password os page" +password);
        WebDriver driver=new ChromeDriver();
        driver.get(url);
        driver.manage().window().maximize();
        System.out.println("Page title is:"+" "+driver.getTitle());
       // WebElement usernamefield= driver.findElement(By.xpath("//input[@name='username']"));
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
       WebElement username1= wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        username1.sendKeys(username);
        WebElement pass=wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.name("password"))));
        pass.sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        //driver.findElement(By.name("password")).sendKeys(password);
    }
}

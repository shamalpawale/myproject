package Synchronization;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class waitsintheselenium {
    public static void main (String [] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
        //Declare explicit wait
       WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
       WebElement simplealertbutton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='click the button to display a confirm box ']")));
       simplealertbutton.click();

       Alert alert = wait.until(ExpectedConditions.alertIsPresent());
       String text = alert.getText();
       System.out.println("Text of alert :" +" " +text);
       alert.accept();
       System.out.println("Alert has been close successfully");
       driver.close();


        }


    }


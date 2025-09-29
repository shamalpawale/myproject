package Synchronization;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;

public class fluentwait {
    public static void main(String args[]){
    WebDriver driver=new EdgeDriver();
   // JavascriptException js=(JavascriptException)driver;
    driver.get("https://testautomationpractice.blogspot.com/");
    driver.manage().window().maximize();

    //declare fluent wait
    Wait<WebDriver> fluentwait=new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(20))
            .pollingEvery(Duration.ofSeconds(2))
            .ignoring(NoSuchElementException.class);

   WebElement element= fluentwait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='START']")));
   element.click();
   System.out.println("Successfully click on the element");
      Actions actions = new Actions(driver);
      actions.sendKeys(Keys.PAGE_DOWN).perform();


    }
}

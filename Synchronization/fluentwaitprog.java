package Synchronization;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;

public class fluentwaitprog {
    public static void main(String args[]) {
        WebDriver driver = new EdgeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.PAGE_DOWN).perform();
        driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
        System.out.println("Successfully click on the element");
        //declare fluent wait
        Wait<WebDriver> fluentwait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class);

        Alert alert = fluentwait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Hi alert is found");
        System.out.println( alert.getText());
        alert.accept();
        System.out.println("Alert close successfully");
        driver.close();



    }
}

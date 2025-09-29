package Frameprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class switchtoframe {
    public static void main(String []args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        Actions action=new Actions(driver);
        WebElement Switch=driver.findElement(By.xpath("//a[text()='SwitchTo']"));
        action.moveToElement(Switch);
        WebElement frame1=driver.findElement(By.xpath("//a[text()='Frames']"));
        action.moveToElement(frame1).click().perform();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("singleframe")));
        String frametitle=driver.getTitle();
       WebElement body= driver.findElement(By.tagName("body"));
        String text=body.getText();
        System.out.println("Title of the frame is:"+" "+frametitle);
        System.out.println("Text of the frame is:"+" "+text);
        WebElement inputbox=driver.findElement(By.xpath("//input[@type='text']"));
        inputbox.sendKeys("This is frame");
        System.out.println(inputbox.getText());
       // inputbox.clear();

    }
}

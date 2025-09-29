package windowhandelsprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class switchwindow {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Windows.html");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        // Actions action =new Actions(driver);
        //  action.sendKeys(Keys.PAGE_DOWN).perform();
        driver.findElement(By.xpath("//a[@target='_blank']")).click();
        driver.findElement(By.xpath("//a[text()='Open Seperate Multiple Windows']")).click();
        driver.findElement(By.xpath("//*[@id=\"Multiple\"]/button")).click();
        String parentwindow = driver.getWindowHandle();
        Set<String> allwindows = driver.getWindowHandles();
        Iterator<String>s=allwindows.iterator();
        for(String window:allwindows){
            if(!window.equals(parentwindow)){
                driver.switchTo().window(window);
//                if(driver.getTitle().equals("Index")){
//                    driver.findElement(By.xpath("//*[@id=\"enterimg\"]")).click();
//                    driver.close();
//                }
                if(driver.getTitle().equals("Selenium")) {
                    driver.findElement(By.xpath("//*[@id=\"main_navbar\"]/ul/li[3]/a")).click();
                    Thread.sleep(4000);
                    driver.close();

                }
            }
        }


//


    }
}

package windowhandelsprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class handlewindows {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.hackerearth.com/windows");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        //String parent=driver.getWindowHandle();
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/a")).click();
        //first way
//        for (String window : driver.getWindowHandles()) {
//            driver.switchTo().window(window);
//            if (driver.getTitle().equals("New Window")) {
//                driver.close();
//            }
//        }
        Set<String> windiwhandler=driver.getWindowHandles();
        Iterator<String> itr= windiwhandler.iterator();
        String parentwindow=itr.next();
        String childwindow=itr.next();
        driver.switchTo().window(childwindow);
        System.out.println("Switch on child window"+" "+driver.getTitle());
        driver.close();
        driver.switchTo().window(parentwindow);
        System.out.println("Parent window title"+" "+ driver.getTitle());
        driver.close();
    }
}


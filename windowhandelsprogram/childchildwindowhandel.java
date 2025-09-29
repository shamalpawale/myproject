package windowhandelsprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class childchildwindowhandel {
    public static void main(String []args){

        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Windows.html");
        driver.manage().window().maximize();
        String parentwin = driver.getWindowHandle();
        driver.findElement(By.xpath("//a[text()='Open Seperate Multiple Windows']")).click();
        WebElement click = driver.findElement(By.xpath("//button[@onclick='multiwindow()']"));
        click.click();
        Set<String>windows= driver.getWindowHandles();
        for(String win:windows) {
            if (!win.equals(parentwin)) {
                driver.switchTo().window(win);
                String title = driver.getTitle();
                if (title.equals("Index")) {
                    String text = driver.findElement(By.id("email")).getAttribute("placeholder");
                    System.out.println("Placeholder value :" + " " + text);
                }
                if (title.equals("Selenium")) {
                    System.out.println("Child window title" + driver.getTitle());
                }
            driver.close();
            }
        }
        driver.switchTo().window(parentwin);
        System.out.println("Title of parent window"+ " " + driver.getTitle());
        driver.quit();


    }
}

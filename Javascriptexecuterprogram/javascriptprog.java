package Javascriptexecuterprogram;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptprog {
    public static void main(String [] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.hackerearth.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        WebElement link= driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[44]/a"));
        //js.executeScript("arguments[0].scrollIntoView(True)",link);
        js.executeScript("arguments[0].scrollIntoView(true)",driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[44]/a")));
        //js.executeScript("arguments[0].style.backgroundColor='yellow'",link);
        js.executeScript("arguments[0].style.border='3px solid yellow'",link);
        js.executeScript("window.scrollBy(0,-1000)");
        js.executeScript("window.scrollBy(0,1000)");
        js.executeScript("window.scrollTo(0,-document.body.scrollHeight)");
        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
        String url=js.executeScript("return document.URL").toString();
        js.executeScript("arguments[0].click();",link);
        js.executeScript("history.back()");
        //WebElement element=driver.findElement(By.xpath("//div[@class='example']/h3"));
        //String elementtext= js.executeScript("return arguments[0].innertext;" ,element).toString();
        System.out.println(url);
    }
}

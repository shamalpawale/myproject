package Javascriptexecuterprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptprogram {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://testautomationpractice.blogspot.com/");
        //javascriptexecuter is used to perform different actions like click,scrolldown,gettitle
        JavascriptExecutor js= (JavascriptExecutor)driver;

        //wait for page load time
        js.executeScript("return document.readyState").equals("Complete");

        //highliting the element
        WebElement pagetext=driver.findElement(By.xpath("//h1[@class='title']"));
        js.executeScript("arguments[0].style.backgroundColor='yellow';",pagetext);

        //highliting with border
        WebElement pagesubtext=driver.findElement(By.xpath("//span[text()='For Selenium, Cypress & Playwright']"));
        js.executeScript("arguments[0].style.border='3px solid red';",pagesubtext);

        //generate an alert
        //js.executeScript("alert('Test Completed!');");

        //to get the text of the webelementelement
        WebElement innertext2=driver.findElement(By.xpath("//label[text()='Name:']"));
        String namefieldtext= (String) js.executeScript("return arguments[0].innerText;",innertext2);
        System.out.println(namefieldtext);

        //get the inner texts of the page
        //String text= (String) js.executeScript("return document.documentElement.innerText;");
        //System.out.println(text);

        //to get title of the page
        String title=js.executeScript("return document.title;").toString();
        System.out.println("Title of the page:"+" " + title);

        //to get url of page
       String URL= js.executeScript("return document.URL;").toString();
        System.out.println("URL of page:" +" "+ URL);

        //zoom in
        js.executeScript("document.body.style.zoom='150%'");

        //zoomout
        js.executeScript("document.body.style.zoom='80%'");


        //Refresh the page
        js.executeScript("history.go(0);");

        //navigate back to main page
        WebElement udemyCourses=driver.findElement(By.linkText("Udemy Courses"));
        js.executeScript("arguments[0].click();",udemyCourses);
        js.executeScript("history.back();");

        //Adding value to namefield
        WebElement Name=driver.findElement(By.id("name"));
        js.executeScript("arguments[0].value='krishna';",Name);

        //Adding value to Emailfield
        WebElement Email=driver.findElement(By.id("email"));
        js.executeScript("arguments[0].value='Radha';",Email);

        //scroll to down
        js.executeScript("window.scrollTo(0,500)");

        //click on radiobutton
        WebElement mail=driver.findElement(By.id("male"));
        js.executeScript("arguments[0].click();",mail);

        //click on checkbox
        js.executeScript("arguments[0].click();",driver.findElement(By.id("sunday")));


        //scroll to bottom of page
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

        //toget the cookies
        String cookie=js.executeScript("return document.cookie;").toString();
        System.out.println("Cookies:" + cookie);

        //using executeAsyncScript
       //var callback = arguments[arguments.length - 1];"
        // It grabs the last argument, which is the callback function Selenium provides.
        //You must call this function to return a result from your async script.
        Object result=js.executeAsyncScript(

                "var callback=arguments[arguments.length-1];"+

                "window.setTimeout(function(){callback('Script completed');},2000);");


        System.out.println(result);

        //set date in calander field
        js.executeScript("arguments[0].setAttribute('value','27-09-2025')",driver.findElement(By.xpath("//input[@id='datepicker']")));
        js.executeScript("arguments[0].setAttribute('value','28-09-2025')",driver.findElement(By.id("txtDate")));

        //domain
        String Domain=js.executeScript("return document.domain;").toString();
        System.out.println("Domain :" + Domain);




    }
}

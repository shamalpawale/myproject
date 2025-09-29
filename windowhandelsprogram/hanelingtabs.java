package windowhandelsprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.w3c.dom.Text;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

public class hanelingtabs {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Windows.html");
        driver.manage().window().maximize();
        String parentwin = driver.getWindowHandle();
        driver.findElement(By.xpath("//a[text()='Open Seperate Multiple Windows']")).click();
        WebElement click = driver.findElement(By.xpath("//button[@onclick='multiwindow()']"));
        //  System.out.println(click.getAttribute("innerText"));
        //   System.out.println(click.getAttribute("onclick"));
        //    System.out.println(click.getAttribute("class"));
        click.click();
        //  System.out.println("Text of the click element:" + click.getText());
        // String cssvalue = driver.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']")).getCssValue("style");
        Set<String> windows = driver.getWindowHandles();
//        //first way
//        for(String window:windows){
//            if(!window.equals(parentwin)){
//               driver.switchTo().window(window);
//                System.out.println("Title of child window"+driver.getTitle());
//                driver.close();
//           }
//          }
//         driver.switchTo().window(parentwin);
//          System.out.println("Parent window Title" + driver.getTitle());
//          driver.quit();

//        for(String wins:windows){
//        driver.switchTo().window(wins);
//        if(driver.getTitle().equals("Index")){
//             driver.close();
//             System.out.println("Windows are closed successfully");
//         }
//         }
//        driver.switchTo().window(parentwin);
//          System.out.println("Parent window Title" + driver.getTitle());
//          driver.quit();

//         for(String win:driver.getWindowHandles()){
//             driver.switchTo().window(win);
//             if(!driver.getTitle().equals("Frames & windows")){
//                 driver.close();
//             }
//         }
//
//        ArrayList<String>list=new ArrayList<>(windows);
//         driver.switchTo().window(list.get(0));
//        System.out.println("Current url"+driver.getCurrentUrl());
//        driver.switchTo().window(list.get(1));
//        System.out.println("Title"+ driver.getTitle());
//        driver.close();
//        driver.switchTo().window(list.get(2));
//        System.out.println("Title"+ driver.getTitle());
//        driver.close();
//        driver.switchTo().window(list.get(0));
//        driver.quit();

//        Iterator<String> itr = windows.iterator();
//        while (itr.hasNext()) {
//            driver.switchTo().window(itr.next());
//            if (!driver.getTitle().equals("Frames & windows")) {
//                //driver.switchTo().window(itr.next());
//                System.out.println(driver.getTitle());
//                driver.close();
//            }
//        }
//        driver.switchTo().window(parentwin);
//        System.out.println("title of parents window" +" "+ driver.getTitle());
//        driver.close();


//                if (driver.getTitle().contains("Index")) {
//                    driver.findElement(By.xpath("//button[text()='Sign In']")).click();
//                    driver.getTitle().equals("SignIn");
//                    System.out.println("Successfully launch the sign in page");
//                }

//                if (driver.getTitle().equals("Selenium")) {
//                    String text = driver.findElement(By.tagName("h1")).getText();
//                    System.out.println("Text of element" + text);
//                    Thread.sleep(2000);
//                    driver.findElement(By.xpath("//a[text()='Submit your talk.']")).click();
//                    Set<String> allWindows = driver.getWindowHandles();
//                    for (String win : allWindows) {
//                        if (!windows.contains(win)) {
//                            driver.switchTo().window(win);
//                            System.out.println("Current title" + " " + driver.getTitle());
//                            driver.close();
//                        }
//                    }
//                    driver.switchTo().window(itr.next());
//                    System.out.println("title"+driver.getTitle());
//                }
//                driver.close();
//            }





      // String parentwindow=itr.next();
       //String childwin1=itr.next();
      // String childwin2=itr.next();



        }

    }


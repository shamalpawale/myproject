package TofindBrokenlinkprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class brokenlinkprogram {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.deadlinkcity.com/");
        //driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        List<WebElement> alllinks = driver.findElements(By.tagName("a"));

        for (WebElement link : alllinks) {
            String herfLink = link.getAttribute("herf");
            if (herfLink == null || herfLink.isEmpty())
                continue;
            // URL uelobj=new URL(herfLink); //www.flipcart.com
            URL urlobj = new URL(herfLink);
            HttpURLConnection httpurlcon = (HttpURLConnection) urlobj.openConnection();
            httpurlcon.connect();
            if (httpurlcon.getResponseCode() >=400)
                System.out.println("Its a broken link" + " " + herfLink + " " + httpurlcon.getResponseCode());

        }
    }
}










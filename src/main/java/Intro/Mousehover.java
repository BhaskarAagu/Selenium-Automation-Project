package main.java.Intro;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousehover {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.spicejet.com/");
        driver.manage().window().maximize();
        String parentwindowid = driver.getWindowHandle();
        WebElement MenuItem = driver.findElement(By.xpath("//div[contains(text(),'Add-ons')]"));

        WebElement Visa= driver.findElement(By.xpath("//div[@class='css-76zvg2 r-homxoj r-ubezar'][normalize-space()='Visa Services']"));

        Actions act = new Actions(driver);

        act.moveToElement(MenuItem).moveToElement(Visa).click().perform();

        Set <String> windows = driver.getWindowHandles();

        Iterator <String > it = windows.iterator();
        String parentid = it.next();
        String childid = it.next();

        driver.switchTo().window(childid);
        driver.switchTo().window(parentid).close();


    }

}


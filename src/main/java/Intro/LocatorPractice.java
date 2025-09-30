package main.java.Intro;

import java.awt.Window;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorPractice {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\A.NARESH\\OneDrive\\Desktop\\Bhaskar\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
        driver.findElement(By.id("nav-search-submit-button")).click();
//		driver.findElement(By.xpath("//span[@class='a-price-symbol']")).click();
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scroll(0,500)");
        driver.findElement(By.xpath("//span[text()='Apple iPhone 11 (64GB) - White']")).click();

    }

}


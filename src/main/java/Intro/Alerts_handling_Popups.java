package main.java.Intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts_handling_Popups {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\A.NARESH\\OneDrive\\Desktop\\Bhaskar\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.id("name")).sendKeys("Alerttest");
        driver.findElement(By.cssSelector("input.btn-style")).click();

//	*** Here we are handling alert popup using alert method and clicking ok by using accept method. and using switchTo used to access that popup

        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();

//	*** In Above popup we saw only 1 button, if we have button like Cancel/No we have a method "dismiss" and we can use. for Positive clicks we have to use accept and for negatives we should use dismiss method.

        int i = 123;
        System.out.println(i);

    }

}

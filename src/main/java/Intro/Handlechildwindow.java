package main.java.Intro;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlechildwindow {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/#");

        driver.findElement(By.cssSelector("a.blinkingText")).click();

        Set <String> windows =driver.getWindowHandles();

        Iterator<String> it = windows.iterator();
        String Parenid = it.next();
        String Childid= it.next();


        driver.switchTo().window(Childid);
        String Text =driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
//		Please email us at mentor@rahulshettyacademy.com with below template to receive response
//
//		String[] splittext = Text.split("at");
//		System.out.println(splittext[0]);
//		splittext[1].trim();
//
//		String[] emaild = splittext[0].split("mentor@rahulshettyacademy.com");
//		System.out.println(emailid[0]);




    }

}


package main.java.Intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlewindow {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\A.NARESH\\OneDrive\\Desktop\\Bhaskar\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");   // - To go to any website we user Get method
        driver.navigate().to("URL which need to move from main page");	// navigat().to(URL) to navigate to other screen from main page
        driver.navigate().back();			// to navigate back from other URL to Main URL
        driver.navigate().forward();		// to navigate back to Previous URL



    }

}


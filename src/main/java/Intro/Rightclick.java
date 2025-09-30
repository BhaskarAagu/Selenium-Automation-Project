package main.java.Intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Rightclick {

    public static void main(String[] args) throws InterruptedException {

//		WebDriverManager.chromedriver().setup();
//		System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.spicejet.com/");
        Thread.sleep(5000);

//		driver.switchTo().alert().dismiss();
        WebElement Button = driver.findElement(By.xpath("//div[contains(text(),'Hotels')]"));

        Actions act = new Actions(driver);


        act.contextClick(Button).perform();

    }

}


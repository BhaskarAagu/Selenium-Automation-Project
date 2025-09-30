package main.java.Intro;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UploadFile {

    public static void main(String[] args) throws InterruptedException, AWTException {

//	*** We have 2 ways to upload a file , one is by sendkeys and other is using robotclass
//		 We use send keys when type=file  available in html code else need to go for robotclass way

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.monsterindia.com/");
        Thread.sleep(5000);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);

//		 First uploading file using sendkeys Method.

        driver.findElement(By.xpath("//span[@class='uprcse semi-bold']")).click();
        driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\theme bug.txt");

        WebElement submit = driver.findElement(By.id("pop_upload"));
        Thread.sleep(2000);
        JavascriptExecutor JS = (JavascriptExecutor)driver;
        JS.executeScript("arguments[0].click()", submit);








    }

}


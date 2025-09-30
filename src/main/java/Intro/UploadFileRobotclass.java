package main.java.Intro;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFileRobotclass {
            public static void main(String[] args) throws InterruptedException, AWTException {

            System.setProperty("webdriver.chrome.driver",
                    "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
            WebDriver driver = new ChromeDriver();
            driver.get("https://www.monsterindia.com/");
            Thread.sleep(5000);
            driver.manage().window().maximize();
            driver.findElement(By.xpath("//span[@class='uprcse semi-bold']")).click();

            WebElement upload = driver.findElement(By.xpath("(//input[@id='file-upload'])[1]"));
            JavascriptExecutor JS = (JavascriptExecutor) driver;
            JS.executeScript("arguments[0].click();", upload);						// tillnow clicked on upload button and browse file window opened

            Robot robo = new Robot();
            robo.delay(2000);
            // need to copy the provided path
            StringSelection ss = new StringSelection("C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\RI Claim Form.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

            //now paste using Ctrl + V and Enter

            robo.keyPress(KeyEvent.VK_CONTROL);
            robo.keyPress(KeyEvent.VK_V);

            robo.keyRelease(KeyEvent.VK_CONTROL);
            robo.keyRelease(KeyEvent.VK_V);

            robo.keyPress(KeyEvent.VK_ENTER);
            robo.keyRelease(KeyEvent.VK_ENTER);

            WebElement submit = driver.findElement(By.id("pop_upload"));
            JS.executeScript("argments[0].click();", submit);

        }



}

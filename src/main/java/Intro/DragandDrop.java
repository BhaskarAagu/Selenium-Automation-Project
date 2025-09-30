package main.java.Intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");

        Thread.sleep(5000);

        Actions act = new Actions(driver);
//		System.out.println(driver.findElement(By.id("box3")));
        WebElement scr = driver.findElement(By.id("box3"));
        WebElement dstn = driver.findElement(By.id("box101"));
        act.dragAndDrop(scr, dstn).perform();

    }

}


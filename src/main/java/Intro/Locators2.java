package main.java.Intro;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators2 {

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        String name = "Bhaskar";
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.rahulshettyacademy.com/locatorspractice");
        driver.findElement(By.id("inputUsername")).sendKeys(name);
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("chkboxOne")).click();
        driver.findElement(By.cssSelector("button[class*='submit']")).click();
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.tagName("p")).getText());
        Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
        Assert.assertEquals(driver.findElement(By.cssSelector("div h2")).getText(), "Hello " +name+",");

//	****	Xpath Method 5 : To find any Element based on its Text. Syntax - //tagname[text()='Text'] .To identify element based on text we have only Xpath we can't do it with CSS
        driver.findElement(By.xpath("//button[text()='Log Out']")).click();
        driver.close();


        //===================== ****** Another way to access Dynamic dropdown - Using Parentxpath Childxpath==========================================
//		Syntax : "Parentxpath Childxpath" - Here only 1 single space between two xpaths

//		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='BLR']")).click();
//		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();


    }

}


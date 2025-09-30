package main.java.Intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class EnableDisable {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

//	*** To find whether a check box or calendar is enabled or disabled.	We use isEnabled / isDisabled methods usually.

//		driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled();   / ** IsEnable is not working properly in selenium

        System.out.println(driver.findElement(By.id("Div1")).getAttribute("style")); // ** Here we used getattribute to
        // get style to know whether is
        // is faded or coloured.

        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();

        if (driver.findElement(By.id("Div1")).getAttribute("style").contains("1")) {
            Assert.assertTrue(true);
        }
        else
        {
            Assert.assertTrue(false);
        }
    }


}


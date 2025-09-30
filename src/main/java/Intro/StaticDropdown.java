package main.java.Intro;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdown {

    @SuppressWarnings("deprecation")
    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub

//	***	IF tag name of a dropdown value  is Select, then that is a Static dropdown. its values wont change.
//	*** 	Select is a class in java  & Static selection dropdown does not support deselect method.

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");


        WebElement staticdropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency")); //*** Here Storing Dropdown address in staticdropdown variable
        Select dropdown = new Select(staticdropdown);
        dropdown.selectByIndex(2);
        System.out.println (dropdown.getFirstSelectedOption().getText());
        dropdown.selectByVisibleText("USD");
        System.out.println(dropdown.getFirstSelectedOption().getText());
        dropdown.selectByValue("INR");
        System.out.println(dropdown.getFirstSelectedOption().getText());


//	WebElement objname = driver.addressof dd
//	Select objname2 = new Select (objname);
//		objname2.SelectByIndex(2); objname2.SelectByValue("value");





    }

}


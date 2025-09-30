package main.java.Intro;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestivedropdown {

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(3000);

        //** Here To access values we are getting autosuggestive values into one variable Options using "findElements" Method and return type is List.
        List<WebElement> Options= driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));  // written Css selector to locate the autosuggestive values main tag.

        for (WebElement option :Options)    // *** Here we are using enhanced for loop to iterate the options. for Every iteration it takes one option and compare with the condition given in if
        {
            if (option.getText().equalsIgnoreCase("india"))
            {
                option.click();
                break;
            }
        }

    }

}


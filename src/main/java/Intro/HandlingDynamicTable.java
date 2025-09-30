package main.java.Intro;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class HandlingDynamicTable {

    public static void main(String[] args) {

//	 Handling Dynamic table -  to find elements inside dynamic table, we have to write dynamic Xpath starting from access to table then header then rows and column

        System.setProperty("webdriver.chrome.driver","C:\\Users\\A.NARESH\\OneDrive\\Desktop\\Bhaskar\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.bseindia.com/");
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
//		in above bse site we navigated to a table and get the values of a column
        List<WebElement> column=	driver.findElements(By.xpath("(//div/table)[1]/tbody/tr/td[3]"));

        System.out.println(	column.size());
        Assert.assertEquals(column.size(), 7, "count mismatched");


        for ( WebElement value:column)
        {
            String val =value.getText();
            System.out.println(val);
        }

        driver.close();


    }

}


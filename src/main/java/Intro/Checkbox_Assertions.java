package main.java.Intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Checkbox_Assertions {

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub


        System.setProperty("webdriver.chrome.driver", "C:\\Users\\A.NARESH\\OneDrive\\Desktop\\Bhaskar\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

//	System.out.println(driver.findElement(By.cssSelector("input[name*='friendsandfamily']")).isSelected()); // isSelected() is the method to know whether checkbox checked or not.

        //=============***** Assertions - Assertions are used to compare actual and expected results in selenium
//		TestNG is one of the selenium Framework. - assertions are implemented by testng so we should have testng jar files.
//		Applying Assert method to know whether checkbox is checked or not instead of printing.

        Assert.assertFalse(driver.findElement(By.cssSelector("input[name*='friendsandfamily']")).isSelected());

        driver.findElement(By.cssSelector("input[name*='friendsandfamily']")).click();

        Assert.assertTrue(driver.findElement(By.cssSelector("input[name*='friendsandfamily']")).isSelected());

//		System.out.println(driver.findElement(By.cssSelector("input[name*='friendsandfamily']")).isSelected()); // isSelected() is the method to know whether checkbox checked or not.

//		*** size method gives the number of elements available in the locator
//		find the count of checkboxes present in the application -  there is common attribute and value type=checkbox using this we can get count.

        System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size()); // ** we used findelements to get count

        driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(2000);
        for (int i=1;i<5;i++) 	// *** The Only differnece between while and forloop is we initialize and put condition and increment in one statement in for loop where as it is in muliple steps in while loop
        {
            driver.findElement(By.id("hrefIncAdt")).click();
        }
        driver.findElement(By.id("btnclosepaxoption")).click();
        Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult");



    }

}


package main.java.Intro;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators3_Creatingmehtod {

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        String name = "Bhaskar";
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

//		Created a method out of main block, To use any method of a class we need to create and object.

        Locators3_Creatingmehtod Obj = new Locators3_Creatingmehtod();
        String Password = Obj.getpassword(driver);

        driver.get("https://www.rahulshettyacademy.com/locatorspractice");
        driver.findElement(By.id("inputUsername")).sendKeys(name);
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys(Password);
        driver.findElement(By.id("chkboxOne")).click();
        driver.findElement(By.cssSelector("button[class*='submit']")).click();
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.tagName("p")).getText());
        Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
        Assert.assertEquals(driver.findElement(By.cssSelector("div h2")).getText(), "Hello " +name+",");

//	****	Xpath Method 5 : To find any Element based on its Text. Syntax - //tagname[text()='Text'] .To identify element based on text we have only Xpath we can't do it with CSS
        driver.findElement(By.xpath("//button[text()='Log Out']")).click();
        driver.close();

// ****	Absolute and Relative Xpath , Absolute xpath is written from root tag, when we write absolute we write with / single slash.

//		****	Xpath Method 6: Sibling - child to parent traverse. which is used to access a button2 which is next to a button1, when multiple sibling tags are under Parent tag.
//		Syntax - //Parent tagname/child tagname/child tagname[1]/following-sibling::tagname[1]   , We should use indexing if multiple tags are preset with same name.
//	 Parent to Child -	(By.xpath("//header/div/button[1]/following-sibling::button[1]"))
//	 Child to Parent - (By.xpath("//header/div/button[1]/parent::div/button[2]"))


    }
    public String getpassword(WebDriver driver) throws InterruptedException
    {
        driver.get("https://www.rahulshettyacademy.com/locatorspractice");
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(1000);
        driver.findElement(By.className("reset-pwd-btn")).click();
        String Passwordtext = driver.findElement(By.cssSelector("form p")).getText();
//		Please use temporary password 'rahulshettyacademy' to Login.
        String[] PasswordArray = Passwordtext.split("'");
//		String[] PasswordArray2 = PasswordArray[1].split("'");
//		PasswordArray2[0]
        String Password = PasswordArray[1].split("'")[0];  // this one line is equal to above two lines but here we are putting text in Password String
        return Password;


    }

}


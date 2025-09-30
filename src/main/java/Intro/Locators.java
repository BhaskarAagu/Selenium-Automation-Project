package main.java.Intro;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
//========================================================Locators===========================================================
//	***	Locators are used to find the html elements in the web page. ID, name, Class Name, Tag Name, CSS Selector, Xpath, Link Text, Partial Link Text


        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Implicit wait it applies on every step of code and wait for min 5 secs until element find.
//	html code: 	<input type="text" placeholder="Username" id="inputUsername" value="">
//		input -> tag name
//		text in red -> attributes
//		text in blue -> attribute associated values
//		**	in HTML terms we call attributes, in selenium terms we call them Locators

        driver.get("https://www.rahulshettyacademy.com/locatorspractice");
        driver.findElement(By.id("inputUsername")).sendKeys("Bhaskar");

//		Here "findElements" is the Method to findElements  and syntax is findElements(By.locator("locartorname")
//		 sendkeys is another method to enter values in textbox, Syntax is  sendkeys("value")

        driver.findElement(By.name("inputPassword")).sendKeys("ddhfakjfkjd");
        driver.findElement(By.className("signInBtn")).click();   // if you find space between class value it should be two classes,we should use only one element value.
//		driver.close();

//***		CSS Selector - CSS selector can be construct in many ways
//	if we have Class Name ->	Method 1 -  tagname.classname
//	if we have ID -> 			Method 2 -  tagname#id
//	if we dont have ID,Class    Method 3 -  Tagname[attribute='Value']
//*** "SelectorsHub" Chrome extension need to add - which helps you to identify find the unique tag and attributes to construct a CSS Selector
//		**** if Chrome extensions not suppport we should find Css/xpath in console - go to console and type like.. Syntax -> $('css selector')

        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());

        driver.findElement(By.linkText("Forgot your password?")).click(); // *** how to find an element is link, when Tag name is a then it is a link - html rule

//	**** ------------------------X Path ----------------------------------------------------------------
//	Method 1 - Syntax - //Tagname[@attribute='value']

        Thread.sleep(1000);  //	*** Elementclickinterception error displayed when page not loaded completely and clicking action performs. So we have to user explicit wait to stable page completely.


        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Bhaskar"); //		**** if Chrome extensions not suppport we should find Css/xpath in console - go to console and type like.. Syntax -> $x('Xpath')

//	***  Css Selector mehtod 3
        driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("bhaskar@gmail.com"); // Used css another method

//	Xpath Method 2  *** Using index when multiple xpaths found. & clear method used to clear text. Syntax- //tagname[@attributename='value'][indexnumber]
        driver.findElement(By.xpath("//input[@type='text'][2]")).clear();

//	*** CSS selector method 4 - Using index to CSS selector, css indexing is different from xpath indexing. Syntax- tagname[attributename='value']:nth-child(indexnumber)
        driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("bhaskar123@gmail.com");

// ***	Xpath Mehtod3 - Using tag name  Syntax- //Parenttagname/childtagname[index]
        driver.findElement(By.xpath("//form/input[3]")).sendKeys("8877446677"); //
        driver.findElement(By.className("reset-pwd-btn")).click();

//	*** CSS selector method5 - Using tag name Syantax - Parenttagname childtagname
        System.out.println(driver.findElement(By.cssSelector("form p")).getText());    //validating message "please user temporary pass........"

        driver.findElement(By.cssSelector("button.go-to-login-btn")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("inputUsername")).sendKeys("Bhaskar");

//	CSS Selector Method 6 -  Syntax - tagname[attributename*='value'] - we can use this when attribute value is keep changing and applied on partial attribute value
        driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("chkboxOne")).click();

//	Xpath Mehtod 4 - Syntax - //tagname[contains(@attribute,'value')]    to use regular experssion we use this

        driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();



    }


}


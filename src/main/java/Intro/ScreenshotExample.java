package main.java.Intro;


import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class ScreenshotExample {
    public static void main(String[] args) throws IOException {

//        TakesScreenshot is an interface in the Selenium WebDriver API.
//
//        Used to capture screenshots of the browser window.
//        import org.openqa.selenium.TakesScreenshot;
//        Implemented by browser drivers like ChromeDriver, FirefoxDriver, etc.
//        Must cast WebDriver to TakesScreenshot to use it.
//        Returns screenshot in various formats via OutputType.

        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);  // it returs File as Output
        FileUtils.copyFile(srcFile, new File("screenshots/example.png"));   //FileUtils is a Class which contains methods like copyfile

    }

//		@AfterMethod
//		public void beforeMethod(ITestResult result) throws IOException {
//
//			if (result.getStatus()==ITestResult.FAILURE)
//			{
//				File scr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//				Files.copy(scr, new File(result.getName()+".png"));
//			}



}


package main.java.Intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Intro {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        //Giving Browserdriver path

        //System.setProperty("webdriver.chrome.driver", "C:\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");


		/* Launching Chrome browser - have a browser driver(ChromeDriver) downloaded and Path should be correct.
        Property of Firefox driver - webdriver.chrome.driver */

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

		/* Launching Firefox browser - have a browser driver(geckodriver) downloaded and Path should be correct.
	        Property of Firefox driver - webdriver.gecko.driver */ // Dont have in this system

//		System.setProperty("webdriver.gecko.driver", "C:\\Bhaskar\\Selenium\\Browser Drivers\\gecko.exe");
//		WebDriver driver1 = new FirefoxDriver();

		/* Launching Edge browser - we should have edge driver(msedgedriver) downladed and path should be correct
		   Property of Edge driver - webdriver.edge.driver */

        System.setProperty("webdriver.edge.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\msedgedriver.exe");
        WebDriver driver2 = new EdgeDriver();

		/* Creating driver class with WebDriver Interface to invoke browser
		   we can also use ChromeDriver class to create object , but if we user ChromeDriver class we can't access the ChromeDriver specific methods in other browsers.	*/


        driver2.get("https://www.facebook.com");
        System.out.println(driver2.getTitle());
        System.out.println (driver2.getCurrentUrl());
//		driver2.close();
    }

}

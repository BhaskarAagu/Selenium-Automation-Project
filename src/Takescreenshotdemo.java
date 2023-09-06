
import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class Takescreenshotdemo {

	public static void main(String[] args) throws 
	IOException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Bhaskar\\Selenium\\Browser Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		
		File scrnsht = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File.copy(scrnsht,new File("C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\screenshot.png"));
		
//		@AfterMethod
//		public void beforeMethod(ITestResult result) throws IOException {
//
//			if (result.getStatus()==ITestResult.FAILURE)
//			{
//				File scr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//				Files.copy(scr, new File(result.getName()+".png"));
//			}

	}

}

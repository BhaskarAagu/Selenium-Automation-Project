package SeleniumTopics;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\A.NARESH\\OneDrive\\Desktop\\Bhaskar\\Browser Drivers\\chromedriver.exe");
		
//		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/flight/search?itinerary=DEL-BLR-11/09/2022&tripType=O&paxType=A-1_C-0_I-0&intl=false&cabinClass=E&ccde=IN&lang=eng");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(5000);
//		driver.switchTo().alert().accept(); 
		driver.findElement(By.xpath("(//div[@class='priceSection'] //span[contains(text(),'Prices')])[1]")).getText();
		
		
//		List<WebElement> list = driver.findElements(By.xpath("//div[@class='priceSection'] //p[contains(text(),'₹')]"));
//		
//			WebElement q;
//		for (int i=0; i<list.size(); i++)
//		{
//			int count = 1;
//			fo
//		}
			
	
	}

}

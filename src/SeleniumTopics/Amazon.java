package SeleniumTopics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {
		
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\A.NARESH\\OneDrive\\Desktop\\Bhaskar\\Browser Drivers\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.amazon.in/");
//			Thread.sleep(5000);
			driver.findElement(By.id("twotabsearchtextbox")).sendKeys("i phone");
			driver.findElement(By.id("nav-search-submit-button")).click();
			System.out.println(driver.findElement(By.xpath("(//span[@class='a-price'])[2]")).getText());
			
			List <WebElement> prices	= driver.findElements(By.xpath("(//span[@class='a-price'])"));
			
			
		}

}

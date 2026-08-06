package seleniumIntrviewPrograms;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class scrollPageVerticallyTillElemnt {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		String browser = "Chrome";
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else if(browser.equalsIgnoreCase("Edge")) {
			driver= new EdgeDriver();
		}else{
			driver = new FirefoxDriver();
		}
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));

		Boolean value =wait.until(ExpectedConditions.numberOfWindowsToBe(1));
		Thread.sleep(15000);
		WebElement connectWithUs_txt =driver.findElement(By.xpath("//div[text()=\"Connect with Us\"]"));

		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);",connectWithUs_txt);
		Assert.assertEquals(value, false,"Single Window get Opened");
		Assert.assertTrue(value,"Its Visible");
		
		JavascriptExecutor jse2 = (JavascriptExecutor) driver;
		jse2.executeScript("argumnets[0].scrollIntoView(true)", connectWithUs_txt);
		
		
		driver.quit();
	}

}

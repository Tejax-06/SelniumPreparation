package practiceTestNg;

import static org.testng.Assert.assertTrue;

import java.sql.Driver;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;

import PageObjectModel.switchWebDriverPage;

public class windowHandles {

	WebDriver driver;
	@BeforeTest
	
	public void lanchBrowser() {
	 driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	Reporter.log("Browser Open",true);
	
	
}
	 @Test
	 
	 
	    public void naviagetToUrl() {
		 driver.get("https://the-internet.herokuapp.com/windows?utm_source=chatgpt.com");
		 switchWebDriverPage swdp = new switchWebDriverPage(driver);
		WebElement link = swdp.getLink();
		 WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		 
		boolean linkisVisible = wait.until(ExpectedConditions.visibilityOf(link)).isDisplayed();
		
		Assert.assertTrue(linkisVisible);
		if(linkisVisible==true) {
			Reporter.log("Element Visibel");
		}
		else {
			Reporter.log("Failed To visible");
		}
		
		String parentwindow = driver.getWindowHandle();
		Reporter.log(parentwindow);
		 link.click();
		 
		 Set<String> handles = driver.getWindowHandles();
		 
		 for(String handle:handles) {
			 
			 Reporter.log(handle,true);
			 if(!handle.equals(parentwindow)) {
				 driver.switchTo().window(handle);
				 Reporter.log(driver.getTitle(),true);
			 }
		 }
	 }
	 
	 

}

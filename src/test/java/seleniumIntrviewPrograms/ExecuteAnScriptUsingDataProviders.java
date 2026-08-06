package seleniumIntrviewPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExecuteAnScriptUsingDataProviders {

	WebDriver driver;
	@DataProvider(name="testData")
	
	public Object[][] TestData(){
	
		Object [][] data = new Object[2][2];
		data[0][0]="https://selectorshub.com/xpath-practice-page/?utm_source=chatgpt.com";
		data[0][1]="Test123@gmail.com";
		
		data[1][0]="https://selectorshub.com/xpath-practice-page/?utm_source=chatgpt.com";
		data[1][1]="Test2345@gmail.com";
		return data;
	}
	
	@Test(dataProvider="testData")
	
	public void TC002(String url,String email) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		WebElement emil_txtField = driver.findElement(By.cssSelector("input[title=\"Email\"]"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(emil_txtField));
		emil_txtField.click();
		emil_txtField.sendKeys(email);
        
		driver.close();
		
	}
}

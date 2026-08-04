package Generic.WebDriverUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.BeforeTest;

public class launchBrowser {

	WebDriver driver;
	@BeforeTest
	
	public WebDriver lanchBrowser() {
	 driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	Reporter.log("Browser Open",true);
    return driver;

	
}
}

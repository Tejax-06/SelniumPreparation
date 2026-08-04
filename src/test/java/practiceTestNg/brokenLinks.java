package practiceTestNg;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Generic.WebDriverUtility.launchBrowser;
import PageObjectModel.switchWebDriverPage;

public class brokenLinks {

	
	WebDriver driver;
	@Test
	public void VerifybrokenLinks() {
	launchBrowser brw = new launchBrowser();
	driver = brw.lanchBrowser();
	driver.get("https://the-internet.herokuapp.com/");
	switchWebDriverPage swb = new switchWebDriverPage(driver);
	
	List<WebElement> links = driver.findElements(By.xpath("//a"));
	System.out.println(links.size());
	
	for(WebElement link:links) {
		
		System.out.println(link.getText());
		
		String url =link.getAttribute("href");
		if(url==null || url.isEmpty()) {
			continue;
		}
		
		try {
			URL linkUrl= new URL(url);
			HttpURLConnection conn =(HttpURLConnection) linkUrl.openConnection();
			conn.setConnectTimeout(5000);
			conn.connect();
			int responsecode= conn.getResponseCode();
			if(responsecode>=400) {
				System.out.println(url+"=== Brokem Link");
			}
			else {
				System.out.println(url+"===Valid Link");
			}
		}
		catch(Exception e) {
			System.out.println(url+"    "+e.getMessage());
		}
		
		
	}
	
	driver.quit();
	
	}
}

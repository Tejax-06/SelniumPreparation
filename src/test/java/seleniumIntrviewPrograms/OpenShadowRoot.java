package seleniumIntrviewPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenShadowRoot {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://selectorshub.com/xpath-practice-page/?utm_source=chatgpt.com");
       WebElement shadowDom_Heading = driver.findElement(By.xpath("//h6[text()='Shadow DOM']"));
       
       JavascriptExecutor jse = (JavascriptExecutor)driver;
       jse.executeScript("arguments[0].scrollIntoView(true)",shadowDom_Heading );
       
       SearchContext Shadowhost = driver.findElement(By.xpath("//div[@id=\"userName\"]")).getShadowRoot();
      WebElement userName_Txt = Shadowhost.findElement(By.cssSelector("[title=\"user name field\"]"));
      userName_Txt.sendKeys("tejas@123");
      
      WebElement password_text = driver.findElement(By.xpath("//div[@id=\"userPass\"]"));
      jse.executeScript("arguments[0].scrollIntoView(true)", password_text);
     
    // password_text.click();
     
     Actions act = new Actions(driver);
     for(int i =1;i<=4;i++) {
     act.sendKeys(Keys.TAB).perform();
     }
     Thread.sleep(3000);
     act.sendKeys("Password@123").perform();
     
     driver.quit();
	}

}

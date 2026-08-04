package IBMJavaPrograms29July2026;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SwitchTheWindow {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
     
       // Thread.sleep(3000);
        WebElement newWindow =driver.findElement(By.xpath("//button[text()=\"New Window\"]"));
        wait.until(ExpectedConditions.visibilityOf(newWindow));
        newWindow.click();
       String parentWindow = driver.getWindowHandle();
       Set<String> Allwindows = driver.getWindowHandles();
       for(String window:Allwindows) {
    	  
    	   if(!window.equals(parentWindow)) {
    		   driver.switchTo().window(window);
    	   }
    	   
       }
       System.out.println(driver.getTitle());
       driver.quit();
	}
}

package interviewPrograms2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenbrowseAndAddwaits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.speedtest.net/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement menue =driver.findElement(By.xpath("//span[text()=\"Menu\"]"));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        boolean visible = wait.until(ExpectedConditions.visibilityOf(menue)).isDisplayed();
        wait.until(ExpectedConditions.elementToBeClickable(menue));
        System.out.println(visible);
        menue.click();
      
      

	}

}

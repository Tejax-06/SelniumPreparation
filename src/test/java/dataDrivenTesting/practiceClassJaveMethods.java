 package dataDrivenTesting;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Generic.WebDriverUtility.*;
import Generic.JavaUtility.DateUtilities;
public class practiceClassJaveMethods {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		DateUtilities dtu = new DateUtilities();
		
		 String time =dtu.GetCurrentSystemDateORTime("HH-MM-SS");
		
		System.out.println(dtu.GetOffsiteDate("dd/MM/YYYY", -30));
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		WebElement heading =driver.findElement(By.xpath("//section[@id=\"login\"]//h2"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement isVisible = wait.until(ExpectedConditions.visibilityOf(heading));
		
		/*
		 * TakesScreenshot ts = (TakesScreenshot)driver; File src =
		 * ts.getScreenshotAs(OutputType.FILE); File dest = new
		 * File("./ScreenShots/testSS"+time+".png"); FileUtils.copyFile(src, dest);
		 * System.out.println("ScreenShot Taken");
		 */
		TakeScreenShots tsM= new TakeScreenShots(driver);
		tsM.TakesScreenShot();
		driver.close();
		
		
	}
	

}

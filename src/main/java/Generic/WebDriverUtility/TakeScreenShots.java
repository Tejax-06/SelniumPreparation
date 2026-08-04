package Generic.WebDriverUtility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class TakeScreenShots {

	WebDriver driver;
	 public TakeScreenShots(WebDriver driver) {
	        this.driver = driver;
	    }
	public void TakesScreenShot() throws IOException {
		
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src =ts.getScreenshotAs(OutputType.FILE);
	    File dest = new File("./ScreenShots/testTejas.png");
	    FileUtils.copyFile(src, dest);
	    
	    
	}
	
	
}

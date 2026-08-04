package interviewPrograms2;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Generic.JavaUtility.DateUtilities;

public class TakeScreenShotWithTimeConcatenatedAndStoreInDestiNationSpecified {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		DateUtilities dut = new DateUtilities();
		String time = dut.GetCurrentSystemDateORTime("HH-MM-ss");
		System.out.println(time);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://www.amazon.com/");
        
        TakesScreenshot tss=(TakesScreenshot)driver;
        File src = tss.getScreenshotAs(OutputType.FILE);
        File dest = new File("./ScreenShots/InterviewSS"+time+".png");
        FileUtils.copyFile(src, dest);
        
        
        TakesScreenshot s1 = (TakesScreenshot)driver;
      File  src2 = s1.getScreenshotAs(OutputType.FILE);
      File Dest2 =new File("./ScreenShots/2ndScreenShot"+time+".png");
      FileUtils.copyFile(src2, Dest2);
        driver.close();
		
	}

}

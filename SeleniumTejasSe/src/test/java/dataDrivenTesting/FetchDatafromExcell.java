package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FetchDatafromExcell {

	public static void main(String[] args) throws IOException {
   
		FileInputStream fis = new FileInputStream("C:\\Users\\User\\Desktop\\SeleniumTesting\\SelloginData.properties");
		Properties pro = new Properties();
		pro.load(fis);
		
		String BROWSER = pro.getProperty("Browser");
		String URL = pro.getProperty("url");
		String USERNAME = pro.getProperty("username");
		String PASSWORD = pro.getProperty("Password");
		
		
		
		FileInputStream ExFile=new FileInputStream("C:\\Users\\User\\Desktop\\SeleniumTesting\\testData.xlsx");
		Workbook Wb = WorkbookFactory.create(ExFile); 
		Sheet sh = Wb.getSheet("Sheet1");
		String name=sh.getRow(1).getCell(2).getStringCellValue();
		String emailId= sh.getRow(1).getCell(3).getStringCellValue();
		
		System.out.println(name);
		System.out.println(emailId);
	
		Random ran = new Random();
		int randomCount =ran.nextInt(100);
		
		WebDriver driver = null;
		
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		
		else {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		 driver.findElement(By.xpath("//input[@id=\"username\"]")).sendKeys(USERNAME);
		 driver.findElement(By.id("password")).sendKeys(PASSWORD);
		 driver.findElement(By.id("submit")).click();
		 
		 WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(home));
		 
		 String text = home.getText();
		 int length =text.length();
		 
		 if(length>=4) {
			 System.out.println("text Is visisble");
		 }
		 
		 Row r=sh.getRow(1);
		 Cell c=r.createCell(5);
		 c.setCellType(CellType.STRING);
		 c.setCellValue(text);
		 
		 FileOutputStream fos = new FileOutputStream("C:\\\\Users\\\\User\\\\Desktop\\\\SeleniumTesting\\\\testData.xlsx");
		 Wb.write(fos);
		 Wb.close();
		 System.out.println(text);
		 home.click();
		 driver.close();
		 
		
	}

}

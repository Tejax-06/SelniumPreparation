package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WriteDtaBackInExcell {

	
	public static  int generateRandonNumber(int number) {
		
		Random ran = new Random();
      int randomValue = ran.nextInt(number);
      return randomValue;
		}
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		int value = generateRandonNumber(100);
    System.out.println(value);
		
      
	/*
	 * WebDriver driver = new ChromeDriver(); driver.manage().window().maximize();
	 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 */
    
    FileInputStream Fis = new FileInputStream("C:\\Users\\User\\Desktop\\SeleniumTesting\\testData.xlsx");
    Workbook wb = WorkbookFactory.create(Fis);
    Sheet sh = wb.getSheet("Sheet1");
    Row r= sh.getRow(3);
    Cell c= r.createCell(1);
    c.setCellType(CellType.STRING);
    c.setCellValue("TestingData");
    FileOutputStream fos = new FileOutputStream("C:\\\\Users\\\\User\\\\Desktop\\\\SeleniumTesting\\\\testData.xlsx");
    wb.write(fos);
    wb.close();
	}

}

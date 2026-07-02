package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class WriteDataBackInExcellPractice {

	
	public static void WriteDataInExcell(String path,String Sheetname,int row,int cel,String cellvalue) throws EncryptedDocumentException, IOException {
	
	FileInputStream fis = new FileInputStream(path);
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(Sheetname);
	Row r = sh.getRow(row);
	Cell c= r.createCell(cel);
	c.setCellType(CellType.STRING);
	c.setCellValue(cellvalue);
	FileOutputStream fos = new FileOutputStream(path);
	wb.write(fos);
	wb.close();
	
	}
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		WriteDataInExcell("C:\\\\Users\\\\User\\\\Desktop\\\\SeleniumTesting\\\\testData.xlsx","Sheet1",3,5,"Testing Method");
		System.out.println("Passed");
	}

}

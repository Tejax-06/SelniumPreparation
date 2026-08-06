package seleniumIntrviewPrograms;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DatProviders2 {

	@DataProvider (name="TestData2")
	
	public Object[][] testData(){
		Object[][] data = new Object[1][2];
		data[0][0]="FirstData";
		data[0][1]="SecondData";
		return data;
	}
	
	@Test(dataProvider="TestData2")
	public void TC001(String s1,String s2) {

		System.out.println(s1);
		System.out.println(s2);
		
}
}
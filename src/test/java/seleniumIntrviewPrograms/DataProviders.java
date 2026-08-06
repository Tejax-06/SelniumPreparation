package seleniumIntrviewPrograms;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviders {

	  //Define The Data Provider
	  @DataProvider(name="TestData")
	public Object[][] tesData() {
		  
		  Object [][] data=new Object[1][2];
		  data[0][0]="Tejas";
		  data[0][1]="Karale";
		   return data;
	  }
	  
	  @Test(dataProvider="TestData")
	public void TC1(String name,String LastName) {
		  
		  System.out.println(name+"  "+LastName);
	  }

	
	
}

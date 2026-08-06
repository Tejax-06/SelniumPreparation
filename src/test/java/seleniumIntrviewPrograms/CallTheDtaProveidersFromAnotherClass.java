package seleniumIntrviewPrograms;

import org.testng.annotations.Test;

public class CallTheDtaProveidersFromAnotherClass {

	
	
	

	@Test(dataProvider="testData",dataProviderClass=ExecuteAnScriptUsingDataProviders.class)
	public void tC3(String url,String email) {
		
		System.out.println(url);
		System.out.println(email);
		
	}
}

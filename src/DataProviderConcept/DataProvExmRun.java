package DataProviderConcept;

import org.testng.annotations.Test;

public class DataProvExmRun {
	@Test(dataProvider="LoginCredentials", dataProviderClass = CustomDataProvClass.class)
	public void LoginTest(String un,String pwd)
	{
		System.out.println(un+":"+pwd);
	}
}

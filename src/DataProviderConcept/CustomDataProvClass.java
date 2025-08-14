package DataProviderConcept;

import org.testng.annotations.DataProvider;

public class CustomDataProvClass {
	@DataProvider(name="LoginCredentials")
	public Object [][] getData()
	{
		Object [][] data= {{"abc@gmail.com","123"},{"ram","111"},{"cdg","456"}};
		return data;
	}
	
}

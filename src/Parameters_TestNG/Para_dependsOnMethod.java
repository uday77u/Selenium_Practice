package Parameters_TestNG;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Para_dependsOnMethod {
	@Test
	public void compose()
	{
		Reporter.log("Message is created",true);
	}
	
	@Test (dependsOnMethods = "compose")
	public void sentItems()
	{
		Reporter.log("Message is delivered",true);
		Assert.fail();
	}
	
	@Test (dependsOnMethods = "sentItems")
	public void delete()
	{
		Reporter.log("Message is deleted",true);
	}
	@Test (priority=1)
	public void closeapp()
	{
		Reporter.log("Byee",true);
	}

}

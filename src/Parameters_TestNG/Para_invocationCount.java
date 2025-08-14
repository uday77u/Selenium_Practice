package Parameters_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Para_invocationCount {
	@Test (invocationCount = 3,priority=1)
	public void demo1()
	{
		Reporter.log("Asia",true);
	}
	@Test
	public void demo2()
	{
		Reporter.log("India",true);
	}
}

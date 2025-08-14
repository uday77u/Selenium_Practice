package Parameters_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Para_priority {
@Test 
	public void demo1()
	{
		Reporter.log("India",true);
	}
@Test (priority=-1)
public void demo2()
{
 Reporter.log("Asia",true);	
}
}

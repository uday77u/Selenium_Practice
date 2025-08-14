package Parameters_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Para_enabled {
@Test (enabled=false)
public void test1()
{
	Reporter.log("Asia",true);
}
@Test
public void test2()
{
	Reporter.log("India",true);
}
}

package scripts;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

public class gmail_scenario_dependeny {
	@Test
	public void compose()
	{
		System.out.println("mail is composed");
	}
	@Test(dependsOnMethods = "compose")
	public void send()
	{
		System.out.println("mail is sent");
		Assert.fail();
	}
	@Test(dependsOnMethods = "send")
	public void sentItems()
	{
		System.out.println("mail is display in sentItems");
	}
	@Test(dependsOnMethods = "sentItems")
	public void Trash()
	{
		System.out.println("mail is displayed in trash");
	}

}

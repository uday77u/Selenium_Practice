package scripts;

import org.testng.annotations.Test;

public class amazon_scen_priority {
	@Test(priority=1)
	public void search()
	{
		System.out.println("product searched");
	}
	@Test(priority=2)
	public void cart()
	{
		System.out.println("product added to cart");
	}
	@Test(priority=3)
	public void checkout()
	{
		System.out.println("product is delivered");
	}
}

package GroupsInTestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Group1 {
	@Test(groups = {"sanity"})
	public void test1()
	{
		System.out.println("Hello India");
	}
	
	@Test (groups = {"sanity" ,"Regression"})
	public void test2()
	{
		System.out.println("Hello Asia");
	}
	
	@Test (groups = {"Regression"})
	public void test3()
	{
		System.out.println("Hello world");
	}
	@Test
	public void test4()
	{
		System.out.println("good morning");
	}


}

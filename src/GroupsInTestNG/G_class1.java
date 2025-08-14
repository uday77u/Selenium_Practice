package GroupsInTestNG;
import org.testng.annotations.Test;

@Test(groups = {"g1"})
public class G_class1 {
	public void test1()
	{
		System.out.println("Hello India");
	}
}

@Test(groups = {"g1"})
class G_class2 {
	@Test (groups = {"sanity" ,"Regression"})
	public void test2()
	{
		System.out.println("Hello Asia");
	}
}

@Test(groups = {"g1"})
class G_class3 {
	@Test (groups = {"sanity" ,"Regression"})
	public void test3()
	{
		System.out.println("Hello world");
	}
}
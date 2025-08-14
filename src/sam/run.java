package sam;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class run {
	@Test //(invocationCount = 5)
public void sample() {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.facebook.com/");
	System.out.println("hi");
}
	@Test
	public void sample2() 
	{
		System.out.println("hello");
	}
}

package testNG_framework;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class soft_assertion {
	@Test
	public void asser() throws InterruptedException
	{
	System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
    ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.findElement(By.id("email")).sendKeys("uday");
	Thread.sleep(3000);
	driver.findElement(By.id("pass")).sendKeys("pass");
	Thread.sleep(1000);
	}

}

package testNG_framework;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class run_Facebook extends baseclass
{
	@Test
	public void run() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.findElement(By.id("email")).sendKeys("uday");
		Thread.sleep(3000);
		driver.findElement(By.id("pass")).sendKeys("pass");
		Thread.sleep(1000);
	}
	

}

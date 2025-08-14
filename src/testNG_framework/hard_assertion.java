package testNG_framework;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class hard_assertion {
	
@Test
public void assertion() throws InterruptedException 
{
	System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
    ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(1000);
	String title = driver.getTitle();
	Assert.assertEquals(title, "OrangeHRM");
	Thread.sleep(2000);
	driver.findElement(By.name("username")).sendKeys("Admin");
	Thread.sleep(1000);
	driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
	Thread.sleep(1000);

	
}
}

package testNG_framework;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class run_fb implements frameWorkConstants{
	@Test
	public void fb_refreshPage() throws InterruptedException
	{
		System.setProperty(chrome_key,chrome_value);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(Base_url_fb);
		Thread.sleep(2000);
		WebElement email_txt = driver.findElement(By.id("email"));
		email_txt.sendKeys("before refresh");
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		/*
		email_txt.sendKeys("after refresh");
		throw StaleElementReferenceException:
		overcome this use POM (page object model)
		*/
		
		pom_class_fb p=new pom_class_fb(driver);
		p.enter_un();
		
		
	}
	

}

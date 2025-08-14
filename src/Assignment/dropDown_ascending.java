package Assignment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class dropDown_ascending {
@Test
public void fbLogin() throws InterruptedException
{
	System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
	ChromeDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//a[text()='Create new account']")).click();
	driver.findElement(By.name("firstname")).sendKeys("Uday");
	driver.findElement(By.name("lastname")).sendKeys("lk");
	
	WebElement drpDay = driver.findElement(By.id("day"));
	Select mD= new Select(drpDay);
	/*
	List<WebElement> mList = mD.getOptions();
	int  rept=mList.size();
	System.out.println(rept);
	ArrayList<String> l1=new ArrayList<String>();
	for(WebElement m1:mList)
	{
		String txt = m1.getText();
		l1.add(txt);
	}
	Collections.sort(l1);
	Thread.sleep(30000);
	*/
	mD.selectByVisibleText("13");
	
	WebElement drpMont = driver.findElement(By.id("month"));
	Select mM= new Select(drpMont);
	mM.selectByVisibleText("Aug");
	
	WebElement drpYear = driver.findElement(By.id("year"));
	Select mY= new Select(drpYear);
	mY.selectByVisibleText("2010");
	
	driver.findElement(By.xpath("//input[@value='2']")).click();
	driver.findElement(By.id("u_0_h_u0")).sendKeys("1234567520");
	driver.findElement(By.id("password_step_input")).sendKeys("12ttyuo");
	Thread.sleep(30000);
	driver.quit();
	
}
}








/*Select drpMonth = new Select(driver.findElement(By.name("Month")));
ArrayList a = new ArrayList();
for(int i=0;i<=11;i++)
{
drpMonth.selectByIndex(i);

	}
	
	
	a.add(drpMonth.selectByIndex(i));*/
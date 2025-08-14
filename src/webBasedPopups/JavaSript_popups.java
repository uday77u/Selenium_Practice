package webBasedPopups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaSript_popups {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice-automation.com/popups/");
		driver.findElement(By.cssSelector("button[id='alert']")).click();
		Thread.sleep(3000);
		Alert al = driver.switchTo().alert();
		Thread.sleep(3000);
		al.accept();
	
		driver.findElement(By.id("confirm")).click();
		Thread.sleep(2000);
		Alert cp = driver.switchTo().alert();
		cp.accept();
		Thread.sleep(3000);
		
		driver.findElement(By.id("confirm")).click();
		Thread.sleep(2000);
		Alert cp1 = driver.switchTo().alert();
		cp1.dismiss();
		
		driver.findElement(By.id("prompt")).click();
		Thread.sleep(2000);
		Alert pr= driver.switchTo().alert();
		pr.sendKeys("ram");
		Thread.sleep(3000);
		pr.dismiss();
		
		driver.findElement(By.id("prompt")).click();
		Thread.sleep(2000);
		Alert pr1= driver.switchTo().alert();
		pr1.sendKeys("abcd");
		Thread.sleep(3000);
		pr1.accept();
		Thread.sleep(3000);
		
		driver.quit();
	}
	

}

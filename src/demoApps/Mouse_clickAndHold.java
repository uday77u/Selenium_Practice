package demoApps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_clickAndHold {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		Thread.sleep(2000);
		
		WebElement circle = driver.findElement(By.id("circle"));
		Actions act=new Actions(driver);
		act.click(circle).perform();
		Thread.sleep(2000);
		act.clickAndHold(circle).perform();
		Thread.sleep(2000);
		act.release(circle).perform();
		Thread.sleep(2000);
		act.doubleClick(circle).perform();
		Thread.sleep(4000);
		driver.quit();
	}

}

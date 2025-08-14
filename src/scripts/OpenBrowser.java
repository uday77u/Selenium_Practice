package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("uday");
		driver.findElement(By.id("pass")).sendKeys("pass");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button"));
		Thread.sleep(50000);
		driver.quit();
		
	}

}

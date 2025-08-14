package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframes {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("https://practice-automation.com/iframes/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		WebElement ifr = driver.findElement(By.id("iframe-1"));
		js.executeScript("window.scrollBy(0,300)");
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		WebElement text = driver.findElement(By.xpath("//a[text()='About Selenium']"));
		js.executeScript("Arguments[0].scrollIntoView", text);
		text.click();

		driver.switchTo().frame(ifr);
		WebElement getstButtn = driver.findElement(By.xpath("//a[@class='getStarted_Sjon']"));
		getstButtn.click();
		System.out.println(driver.getTitle());
		driver.quit();

	}

}

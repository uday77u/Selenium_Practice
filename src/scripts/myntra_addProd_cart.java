package scripts;

import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.remote.server.handler.ExecuteScript;

public class myntra_addProd_cart {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[contains(@placeholder,'Search ')]")).sendKeys("shoes"+Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//img[@title='Roadster Men Brown Textured PU Sneakers']")).click();
		Thread.sleep(1000);
		//Actions act = new Actions(driver);
		//act.sendKeys(Keys.ARROW_DOWN).perform();
		//JavascriptExecutor js=(JavascriptExecutor) driver;
		//js.executeScript("window.scrollby(0,1000)");
		driver.findElement(By.xpath("div[class='size-buttons-buttonContainer']|//p[text()='10']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}

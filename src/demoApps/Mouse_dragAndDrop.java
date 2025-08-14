package demoApps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_dragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=1&scenario=3");
		Thread.sleep(2000);
		
		WebElement LaptopAcc = driver.findElement(By.xpath("//div[@class='drop-column min-h-[200px] bg-slate-100']"));
		WebElement MobAcc = driver.findElement(By.cssSelector("div[class='drop-column  min-h-[200px] bg-slate-100']"));
		
		WebElement mobCharger = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement laptpChrger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement mobCovr = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement lptpCovr = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		
		Actions act=new Actions(driver);
		act.dragAndDrop(mobCharger, MobAcc).perform();
		Thread.sleep(2000);
		act.dragAndDrop(mobCovr, MobAcc).perform();
		Thread.sleep(2000);
		act.dragAndDrop(laptpChrger, LaptopAcc).perform();
		Thread.sleep(2000);
		act.dragAndDrop(lptpCovr, LaptopAcc).perform();
		Thread.sleep(2000);
		driver.quit();

	}
	

}

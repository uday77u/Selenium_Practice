package mouseActionsConcept;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverAction {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./softwareupdate/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://myntra.com/");
		Thread.sleep(2000);
		WebElement Men_tab = driver.findElement(By.xpath("//a[@data-group='men']"));
		Actions act = new Actions(driver);
		act.moveToElement(Men_tab).perform();
		WebElement SwtShirt = driver.findElement(By.xpath("//a[text()='Jackets & Sweatshirts']"));
		act.moveToElement(SwtShirt).click().perform();
		Thread.sleep(2000);
		driver.quit();
	}

}

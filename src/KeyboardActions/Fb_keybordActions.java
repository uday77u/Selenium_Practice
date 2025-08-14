package KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fb_keybordActions {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		Thread.sleep(2000);
		WebElement user_name = driver.findElement(By.name("email"));
		user_name.sendKeys("passing some data");
		Thread.sleep(1000);
		user_name.sendKeys(Keys.CONTROL+"a");
		Thread.sleep(1000);
		user_name.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(1000);
		driver.quit();

	}

}

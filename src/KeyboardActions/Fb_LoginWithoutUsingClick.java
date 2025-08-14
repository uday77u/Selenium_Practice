package KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fb_LoginWithoutUsingClick {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		driver.findElement(By.name("email")).sendKeys("gfthh");
		driver.findElement(By.id("pass")).sendKeys("45558785");
		driver.findElement(By.name("login")).sendKeys(Keys.ENTER);
		driver.quit();
	}

}

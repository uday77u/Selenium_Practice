package KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class enterUserNameWithElmtAdrs_notUseOtherAdrsToLogin {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		Thread.sleep(2000);
		WebElement userName = driver.findElement(By.name("email"));
		userName.sendKeys("abcd",Keys.TAB,"123456",Keys.TAB,Keys.TAB, Keys.ENTER);
		Thread.sleep(2000);
		driver.quit();
	}

}

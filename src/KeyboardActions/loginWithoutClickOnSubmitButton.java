package KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginWithoutClickOnSubmitButton {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		driver.findElement(By.name("email")).sendKeys("gfthh");
		driver.findElement(By.id("pass")).sendKeys("45558785");
		driver.findElement(By.name("login")).submit();
		Thread.sleep(2000);
		driver.quit();

	}

}

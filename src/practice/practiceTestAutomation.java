package practice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practiceTestAutomation {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name='username']")).sendKeys("student");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("Password123");
		driver.findElement(By.cssSelector("button[id='submit']")).click();
		Thread.sleep(3000);
		driver.quit();
	}
}

package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class Synch_visible_element {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--start-maximizeed");
		WebDriver driver = new ChromeDriver(opt);
	//	WebDriverWait wait=new WebDriverWait(driver, 10);
		driver.get("www.flipkart.com");
		driver.findElement(By.name("email")).click();
		
		

	}

}

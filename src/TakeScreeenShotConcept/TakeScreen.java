package TakeScreeenShotConcept;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreen {

	public static void main(String[] args) throws InterruptedException {
		String gc_key="webdriver.chrome.driver";
		String gc_value="./software/chromedriver.exe";
		System.setProperty(gc_key,gc_value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		Thread.sleep(2000);
	}

}

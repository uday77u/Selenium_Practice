package parallel_execution_concept;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class paralell {
	@Parameters({"browser"})
	@Test
	public void exe(String browser)
	{
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		System.setProperty("webdriver.gecko.driver", "./software/geckodriver.exe");
		if(browser.equals("firefox"))
		{
			WebDriver driver = new FirefoxDriver();
			driver.get("https://www.flipkart.com/");
		}
		else
		{
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.flipkart.com/");
		}
	}
	

}

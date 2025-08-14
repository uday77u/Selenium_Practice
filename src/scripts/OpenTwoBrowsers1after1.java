package scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenTwoBrowsers1after1 {
	public static void chrome()
	{
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://amazon.com/");
		//driver.close();
		driver.quit();
	}
	public static void firefox()
	{
		System.setProperty("webdriver.gecko.driver", "./software/geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://amazon.com/");
		//driver.close();
		driver.quit();
	}
	/* for msEdge
	 public static void Edge()
	{
		System.setProperty("webdriver.edge.driver", "./software/edgeodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://amazon.com/");
		//driver.close();
		driver.quit();
	}*/
	
	public static void main(String[] args) {
		chrome();
		firefox();
	}
}

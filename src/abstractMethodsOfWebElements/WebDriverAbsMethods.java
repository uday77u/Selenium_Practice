package abstractMethodsOfWebElements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverAbsMethods {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./softwareupdate/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://amazon.com/");
		
		String title = driver.getTitle();
		System.out.println("Title: "+title);
		
		String crntURL = driver.getCurrentUrl();
		System.out.println("Current URL: "+crntURL);
		
		String pageSrc = driver.getPageSource();
		//System.out.println(pageSrc+"\n");
		if(pageSrc.contains("Login"))
		{
			System.out.println("Login is present in source page");
		}
		else
		{
			System.out.println("Login is not present in source page");
		}
		
		driver.navigate().refresh();
		//driver.close();
		driver.quit();
		
	}

}

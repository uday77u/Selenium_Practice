package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class fbLogin_diffLocators {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./softwareupdate/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		driver.findElement(By.name("email")).sendKeys("gfthh");
		driver.findElement(By.id("pass")).sendKeys("45558785");
		driver.findElement(By.cssSelector("button[type='submit']"));
		String src = driver.getPageSource();
		String srcPrase = "Facebook helps you connect and share with the people in your life.";
		if(src.contains(srcPrase))
		{
			System.out.println("contains prase");
		}
		driver.quit();
	}

}

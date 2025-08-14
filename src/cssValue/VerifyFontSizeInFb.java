package cssValue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyFontSizeInFb {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		WebElement welcomeTxt = driver.findElement(By.xpath("//h2[contains(text(),'Facebook')]"));
		String fbFntSz = welcomeTxt.getCssValue("font-size");
		if(fbFntSz.equals("28px"))
		{
			System.out.println("fontsize matching");
		}
		else
		{
			System.out.println("not matching font-size:"+fbFntSz);
		}
		Thread.sleep(2000);
		driver.quit();

	}

}

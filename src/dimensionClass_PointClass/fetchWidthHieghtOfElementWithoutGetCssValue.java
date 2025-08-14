package dimensionClass_PointClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fetchWidthHieghtOfElementWithoutGetCssValue {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		Thread.sleep(2000);
		WebElement login_button = driver.findElement(By.name("login"));
		Dimension size=login_button.getSize();
		int w = size.getWidth();
		int h = size.getHeight();
		System.out.println("width:"+w+" height:"+h);
		driver.quit();
	}

}

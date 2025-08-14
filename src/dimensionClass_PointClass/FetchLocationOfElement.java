package dimensionClass_PointClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchLocationOfElement {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		Thread.sleep(2000);
		WebElement signUp_link = driver.findElement(By.xpath("//a[text()='Sign Up']"));
		Point p = signUp_link.getLocation();
		int x = p.getX();
		int y = p.getY();
		System.out.println("x:"+x+" y:"+y);
		driver.quit();
	}

}

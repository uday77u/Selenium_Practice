package testNG_framework;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class run_pom_login_fb {
	@Test
	public void run() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		pom_class_login p=new pom_class_login(driver);
		p.enter_un().sendKeys("hiBabe");
		Thread.sleep(2000);
		p.enter_pass().sendKeys("myPassword");
		Thread.sleep(2000);
		p.click_btn().click();
	}

}

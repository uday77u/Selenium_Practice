package scripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class OpenEmptyBrowser {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		new ChromeDriver();
		
		
	}

}

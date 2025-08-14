package FB_generic;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import FB_utils.DefectsScreenShot;
import FB_utils.PropFetch;

public class Base_class implements FWK_constants {
	public WebDriver driver;
	@BeforeMethod
	public void OpenEmptyChromeBrowser() throws FileNotFoundException, IOException
	{
		System.setProperty(ch_key,ch_value);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get( PropFetch.getProp(prop_path, prop_Ukey));
	}
	
	@AfterMethod
	public void quit_browser(ITestResult res) throws IOException
	{
		if(ITestResult.FAILURE==res.getStatus())
		{
			DefectsScreenShot.getPhoto(driver);
			System.out.println("Defect screenshot updated");
		}
		driver.quit();
	}
}

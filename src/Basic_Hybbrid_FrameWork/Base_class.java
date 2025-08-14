package Basic_Hybbrid_FrameWork;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base_class implements constant_FW {
	WebDriver driver;
@BeforeMethod
public void launch_chrome()
{
	System.setProperty(chrome_key,chrome_value);
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
}
@AfterMethod
public void quit_chrome(ITestResult res) throws IOException
{
	if(ITestResult.FAILURE==res.getStatus())
	{
		DefectsScreenShot.getPhotoUpdate(driver);
	}
	driver.quit();
}
}

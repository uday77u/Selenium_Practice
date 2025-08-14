package Basic_Hybbrid_FrameWork;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class DefectsScreenShot{
	public static void getPhoto(WebDriver driver) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dst = new File("C:\\Users\\Udayashankar\\Desktop\\photos\\defect.png");
		FileHandler.copy(src, dst);
	}

	public static void getPhotoUpdate(WebDriver driver) throws IOException
	{
		Date d=new Date();
		String d1 = d.toString();
		String da = d1.substring(4, 21);
		da=da.replace(":", "-");
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dst = new File("C:\\Users\\Udayashankar\\Desktop\\photos\\Defect"+da+".png");
		FileHandler.copy(src, dst);
	}
}

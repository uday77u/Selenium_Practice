package dropDownConcept;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class findDuplicatesIn2DropDowns {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:\\Users\\Udayashankar\\Desktop\\sample.html");
		Thread.sleep(2000);
		
		WebElement drpAdrs1 = driver.findElement(By.xpath("//select[@id='CountryAsianC']"));
		Select sel1=new Select(drpAdrs1);
		List<WebElement> options1 = sel1.getOptions();
		
		WebElement drpAdrs2 = driver.findElement(By.xpath("//select[@id='CountryAmericanC']"));
		Select sel2=new Select(drpAdrs2);
		List<WebElement> options2 = sel2.getOptions();
		
		for(WebElement option1:options1)
		{
			String txt1 = option1.getText();
			for(WebElement option2:options2)
			{
				String txt2 = option2.getText();
				if(txt1.equals(txt2))
				{
					System.out.println("Duplicate option: "+txt1);
				}
			}
		}
		driver.quit();
	}

}

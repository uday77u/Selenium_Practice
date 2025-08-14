package dropDownConcept;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class htmlDropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:\\Users\\Udayashankar\\Desktop\\sample.html");
		Thread.sleep(2000);
		WebElement drpAdrs = driver.findElement(By.xpath("//select[@id='City dropDown']"));
		Select sel=new Select(drpAdrs);
		if(sel.isMultiple()==true)
		{
			System.out.println("It is multiple select dropdown");
		}
		else
		{
			System.out.println("It is single select dropdown");
		}
		sel.selectByIndex(3);
		Thread.sleep(2000);
		
		sel.selectByValue("E");
		Thread.sleep(2000);
		
		sel.selectByVisibleText("Bengaluru");
		Thread.sleep(2000);
		
		//sel.deselectAll();
		//Thread.sleep(2000);
		List<WebElement> options = sel.getOptions();
		int count = options.size();
		System.out.println("\nno of elements in dropdown:"+count);
		for(WebElement option:options)
		{
			String txt = option.getText();
			System.out.println(txt);
		}
		System.out.println("\ndisplay selected options");
		List<WebElement> sel_options = sel.getAllSelectedOptions();
		for(WebElement option:sel_options)
		{
			String txt = option.getText();
			System.out.println(txt);
		}
		WebElement option = sel.getFirstSelectedOption();
		String txt = option.getText();
		System.out.println("The 1st elmt in drpdn: "+txt);
		driver.quit();
	}

}

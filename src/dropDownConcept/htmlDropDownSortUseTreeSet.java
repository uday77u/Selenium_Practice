package dropDownConcept;

import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class htmlDropDownSortUseTreeSet {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:\\Users\\Udayashankar\\Desktop\\sample.html");
		Thread.sleep(2000);
		WebElement drpAdrs = driver.findElement(By.xpath("//select[@id='City dropDown']"));
		Select sel=new Select(drpAdrs);
		List<WebElement> options = sel.getOptions();
		//for ascending order
		//TreeSet<String> tree_set= new TreeSet<String>();
		
		//for descending order
		TreeSet<String> tree_set = new TreeSet<String>(Collections.reverseOrder());
		
		for(WebElement option:options)
		{
			String txt = option.getText();
			tree_set.add(txt);
		}
		Thread.sleep(2000);
		for(String sortedTxt:tree_set)
		{
			System.out.println(sortedTxt);
		}
		driver.quit();
	}

}

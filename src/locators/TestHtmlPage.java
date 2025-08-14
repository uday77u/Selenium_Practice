package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestHtmlPage {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./softwareupdate/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:\\Users\\Udayashankar\\Desktop/sample.html");
		
		WebElement textFld = driver.findElement(By.tagName("input"));
		textFld.sendKeys("raam");
		
		driver.findElement(By.id("userpass")).sendKeys("ShreeRaam");
		
		driver.findElement(By.className("frg")).click();
		driver.navigate().back();
		
		driver.findElement(By.linkText("Inbox(10)")).click();
		driver.navigate().back(); 
		
		driver.findElement(By.partialLinkText("Ama")).click();
		driver.navigate().back();
		
		driver.findElement(By.cssSelector("a[href='http://www.flipkart.com']")).click();
		driver.navigate().back();
		driver.findElement(By.cssSelector("input[placeholder='enter name']")).sendKeys("abcd");
		driver.findElement(By.cssSelector("input[id='userpass']")).sendKeys("abcd");
		
		
		WebElement priceBurgerEle =driver.findElement(By.xpath("//td[text()='Burger']/../td[3]"));
		String burgPrice = priceBurgerEle.getText();
		System.out.println("burger Price: "+burgPrice);
		WebElement kgfCollElemt = driver.findElement(By.xpath("//td[text()='KGF']/following-sibling::td"));
		String kgfColl = kgfCollElemt.getText();
		System.out.println("KGF coolection: "+kgfColl);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
		driver.findElement(By.xpath("(//input[@type='checkbox'])[4]")).click();
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[position() mod 2=0]")).click();
		driver.findElement(By.xpath("(//input[@type='checkbox'])[last()-3]")).click();
		Thread.sleep(2000);
		driver.quit();
	}

}

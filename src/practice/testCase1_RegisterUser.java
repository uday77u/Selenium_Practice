package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class testCase1_RegisterUser {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://automationexercise.com");
		String homePageUrl="http://automationexercise.com/";
		String actualUrl=driver.getCurrentUrl();
		if(homePageUrl.equals(actualUrl))
		{
			System.out.println("Home page is visible successfully \t-PASS");
		}
		else
		{
			System.out.println("Home page is mismatch\t -FAIL");
			System.out.println("homepage:- "+homePageUrl+"\nactualurl:- "+actualUrl+"\n");
		}
		WebElement SignupLoginBtn = driver.findElement(By.cssSelector("a[href='/login']"));
		SignupLoginBtn.click();
		
		WebElement signupText = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
		boolean signTextPresent = signupText.isDisplayed();
		if(signTextPresent==true)
		{
			System.out.println("'New User Signup!' is visible \t -PASS\n");
			Thread.sleep(3000);
		}
		else
		{
			System.out.println("'New User Signup!' is not visible\t -FAIL\n");
		}
		String MyName="Shree Raam";
		driver.findElement(By.cssSelector("input[name='name']")).sendKeys(MyName);
		driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("MyEmail@abc");
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
		boolean EntAccInfTxtVissible = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).isDisplayed();
		if(EntAccInfTxtVissible==true)
		{
			System.out.println("Enter Account Information is visible\t-PASS\n");
		}
		else
		{
			System.out.println("Enter Account Information is not visible\t-FAIL\n");
		}
		driver.findElement(By.id("id_gender1")).click();
		driver.findElement(By.id("password")).sendKeys("abc@pqr123");
		Select selDay = new Select(driver.findElement(By.id("days")));
		selDay.selectByVisibleText("20");
		Select selMonth = new Select(driver.findElement(By.id("months")));
		selMonth.selectByVisibleText("May");
		Select selYear = new Select(driver.findElement(By.id("years")));
		selYear.selectByVisibleText("2010");
		driver.findElement(By.id("newsletter")).click();
		driver.findElement(By.id("optin")).click();
		driver.findElement(By.id("first_name")).sendKeys("abc");
		driver.findElement(By.id("last_name")).sendKeys("pqr");
		driver.findElement(By.id("company")).sendKeys("xyz");
		driver.findElement(By.id("address1")).sendKeys("street road");
		driver.findElement(By.id("address2")).sendKeys("near dmart");
		Select selCtry = new Select(driver.findElement(By.id("country")));
		selCtry.selectByVisibleText("Canada");
		driver.findElement(By.id("state")).sendKeys("stateA");
		driver.findElement(By.id("city")).sendKeys("cityD");
		driver.findElement(By.id("zipcode")).sendKeys("zipcode452");
		driver.findElement(By.id("mobile_number")).sendKeys("77413254");
		driver.findElement(By.xpath("//button[text()='Create Account']")).click();
		System.out.println("Title:-"+driver.getTitle());
		boolean AccCrtText = driver.findElement(By.xpath("//b[text()='Account Created!']")).isDisplayed();
		if(AccCrtText==true)
		{
			System.out.println("Account Created! is successully \t-PASS");
		}
		else
		{
			System.out.println("Account Created! is not successully \t-FAIL");
		}
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		System.out.println("Title:-"+driver.getTitle());
		String uNamedisp = driver.findElement(By.xpath("//i[@class='fa fa-user']/../b")).getText();
		Thread.sleep(3000);
		if(uNamedisp.equals(MyName))
		{
			System.out.println("Verify that 'Logged in as username' is visible\t -PASS");
		}
		else
		{
			System.out.println("Verify that 'Logged in as username' is not visible\t -FAIL");
			System.out.println("myName:-"+MyName+"\tdispName:-"+uNamedisp);
			System.out.println(MyName.length()+" "+uNamedisp.length());
		}
		driver.findElement(By.xpath("//a[text()=' Delete Account']")).click();
		boolean AccDltedTxt = driver.findElement(By.xpath("//b[text()='Account Deleted!']")).isDisplayed();
		if(AccDltedTxt==true)
		{
			System.out.println("'ACCOUNT DELETED!' is visible\t -PASS");
			 driver.findElement(By.xpath("//a[text()='Continue']")).click();
		}
		else
		{
			System.out.println("'ACCOUNT DELETED!' is not visible\t -FAIL");
		}
		
		driver.quit();
	}

}


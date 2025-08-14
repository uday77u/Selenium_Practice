package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class testCase2_loginWithCorrectUserNamePassword {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./softwareupdate/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://automationexercise.com");
		String homePageUrl="Automation Exercise";
		String actualUrl=driver.getTitle();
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
		}
		else
		{
			System.out.println("'New User Signup!' is not visible\t -FAIL\n");
		}
		String MyEmail="MyEmail@abc";
		driver.findElement(By.cssSelector("input[name='email']")).sendKeys(MyEmail);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("abc@pqr123");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		Thread.sleep(3000);
		
		String MyName="Shree Raam";
		String uNamedisp = driver.findElement(By.xpath("//i[@class='fa fa-user']/../b")).getText();
		if(uNamedisp.equals(MyName))
		{
			System.out.println("Verify that 'Logged in as username' is visible\t -PASS");
		}
		else
		{
			System.out.println("Verify that 'Logged in as username' is not visible\t -FAIL");
			System.out.println("myName:-"+MyName+"\tdispName:-"+uNamedisp);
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

package FB_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

import FB_generic.Base_page;

public class pom_fb extends Base_page {

	@FindBy(id = "email")
	private WebElement un_txtField;
	
	@FindBy(id = "pass")
	private WebElement pass_txtField;
	
	@FindBy(name = "login")
	private WebElement lgn_btn;
	
	public pom_fb(WebDriver driver) {
		super(driver);
	}
	
	public void un_txtFieldM(String un)
	{
		un_txtField.sendKeys(un);
	}
	
	public void pass_txtFieldM(String pwd)
	{
		pass_txtField.sendKeys(pwd);
	}
	public void login_btnM()
	{
		lgn_btn.click();
	}

}

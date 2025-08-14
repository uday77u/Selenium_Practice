package Basic_Hybbrid_FrameWork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom_fk_login {
	@FindBy(xpath="(//input[@type='text'])[2]")
	private WebElement email_txt;
	
	@FindBy (xpath="//button[text()='Request OTP']")
	private WebElement OTP_btn;
	
	@FindBy(id = "email")
	public WebElement un_txt;
	
	@FindBy(id = "pass")
	public WebElement pass_txt;
	
	@FindBy(name = "login")
	public WebElement lgn_btn;
	
	public pom_fk_login(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	 public WebElement enter_email()
	{
		return email_txt;
	}
	public WebElement click_otp_req()
	{
		return OTP_btn;
	}
	public WebElement enter_un()
	{
		return un_txt;
	}
	
	public WebElement enter_pass()
	{
		return pass_txt;
	}

	public WebElement click_btn()
	{
		return lgn_btn;
	}

}

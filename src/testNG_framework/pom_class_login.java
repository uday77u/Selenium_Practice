package testNG_framework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom_class_login {
	//stage1-- declaration
		@FindBy(id = "email")
		public WebElement un_txt;
		
		@FindBy(id = "pass")
		public WebElement pass_txt;
		
		@FindBy(name = "login")
		public WebElement lgn_btn;
		
		
		//stage2-- initialization
		public pom_class_login(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		//stage3 -- declaration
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

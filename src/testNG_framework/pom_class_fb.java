package testNG_framework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom_class_fb {
    //stage1-- declaration
	@FindBy(id = "email")
	public WebElement un_txt;
	
	//stage2-- initialization
	public pom_class_fb(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//stage3 -- declaration
	public void enter_un()
	{
		un_txt.sendKeys("hi");
	}
	
}

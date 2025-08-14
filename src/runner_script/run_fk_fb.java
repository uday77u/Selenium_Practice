package runner_script;

import org.testng.annotations.Test;
import generic_script.*;
import pom_script.*;

public class run_fk_fb extends Base_class{
@Test(priority = 0, enabled=false)
public void run_fk() throws InterruptedException
{
	pom_fk_login fk=new pom_fk_login(driver);
	driver.get(url_flipKart);
    fk.enter_email().sendKeys("uday@gmail.com");
	Thread.sleep(2000);
	fk.click_otp_req().click();
	Thread.sleep(2000);
}

@Test(priority = 1)
public void run_fb() throws InterruptedException
{
	pom_fk_login fb=new pom_fk_login(driver);
	driver.get(url_facebook);
	fb.un_txt.sendKeys("udayashankkar@gmail.com");
	Thread.sleep(2000);
	fb.pass_txt.sendKeys("uday123");
	Thread.sleep(2000);
	fb.lgn_btn.click();
	Thread.sleep(5000);
}
}

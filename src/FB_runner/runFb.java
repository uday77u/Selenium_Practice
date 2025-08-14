package FB_runner;
import org.testng.Assert;
import org.testng.annotations.Test;

import FB_generic.Base_class;
import FB_pom.pom_fb;


public class runFb extends Base_class {
	
		@Test
		public void run_fk() throws InterruptedException
		{
			pom_fb fb=new pom_fb(driver);
		    fb.un_txtFieldM("iuytr");
			Thread.sleep(2000);
			fb.pass_txtFieldM("458522");
			Thread.sleep(2000);
			fb.login_btnM();
			Thread.sleep(2000);
			String title = driver.getTitle();
			System.out.println(title);
			Assert.assertEquals(title,"fb home");
		}

}

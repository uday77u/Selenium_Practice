package Reports;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.testng.annotations.Test;

public class logReport {
	@Test
	public void console()
	{
		BasicConfigurator.configure();
		Logger log=Logger.getLogger(this.getClass().getName());
		log.warn("warning message");
		log.error("error message");
		log.info("tc info");
	}
}

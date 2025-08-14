package Reports;

import java.io.IOException;

import org.apache.log4j.Appender;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
import org.testng.annotations.Test;

public class LogReportFile {
@Test
public void report() throws IOException
{
	PatternLayout layout = new PatternLayout("%d %c %m %n");
	Appender append = new FileAppender(layout, "./reports/log4jReport.log");
	BasicConfigurator.configure(append);
	Logger log=Logger.getLogger(this.getClass().getName());
	log.warn("warning message");
	log.error("error message");
	log.info("tc info");
	
}
}

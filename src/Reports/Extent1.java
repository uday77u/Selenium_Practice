package Reports;

import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class Extent1 {
@Test
public void report1() {
	
	ExtentReports vReport = new ExtentReports("./reports/extRep.html",false);
	ExtentTest test=vReport.startTest("testcase1");
	test.log(LogStatus.PASS, "tc passed");
	test.log(LogStatus.FAIL, "tc is failed");
	test.log(LogStatus.SKIP, "tc is skipped");
	vReport.endTest(test);
	vReport.flush();
}
}


package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNgReport {

	@Test
    public void testSuccess() {
        Assert.assertTrue(true);
    }

    @Test
    public void testFailure() {
        Assert.assertTrue(false, "This test fails");
    }

    @Test(dependsOnMethods = {"testFailure"})
    public void testSkipped() {
        System.out.println("This will be skipped");
    }
}


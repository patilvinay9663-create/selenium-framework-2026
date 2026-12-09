package tests;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTest {

	@Test
	public void loginTest() {
	    System.out.println("Login test executed");
	    //Assert.fail("Login test failed intentionally");
	}

	@Test(dependsOnMethods = "loginTest", alwaysRun = true)
	public void checkoutTest() {
	    System.out.println("Checkout test executed");
	}
	

}

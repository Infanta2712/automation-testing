package learning_testing;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled_Attribute {

	@Test(priority=2)
	public void loginTest() {
		Reporter.log("logged in successfully...",true);
	}
	@Test(enabled=false)
	public void registerTest() {
		Reporter.log("registered succesfully..",true);
	}
	@Test(priority=3)
	public void addToCart{
		
		

	}

}

package learning_testing;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethods_Attribute {
	@Test(dependsOnMethods="registerTest")
	public void loginTest() {
		Reporter.log("logged in successfully...",true);
	}
	@Test
	public void registerTest() {
		Reporter.log("registered succesfully...",true);
	}
	@Test(dependsOnMethods= {"registerTest","loginTest"})
	public void addToCartTest() {
		Reporter.log("Product added to cart successfully..",true);
	}
}
	
	

	
		

	



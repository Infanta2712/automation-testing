package learning_testing;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class configuration_annotations {
	@Test
	public void addToCart() {
		Reporter.log("executing add to cart test case",true);
	}

	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("executing before suite",true);

	}
	@AfterSuite
	public void afterSuite() {
		Reporter.log("executing after suite",true);
	}
	@BeforeTest
	public void beforeTest() {
		Reporter.log("executing before test",true);
	}
	@AfterTest
	public void afterTest() {
		Reporter.log("executing after test",true);
	}
	@BeforeClass
	public void beforeClass() {
		Reporter.log("executing before class",true);
	}
	@AfterClass
	public void afterClass() {
		Reporter.log("executing after class",true);
	}
	@BeforeMethod
	public void beforeMethod() {
		Reporter.log("executing before method",true);
	}
	@AfterMethod
	public void afterMethod() {
		Reporter.log("executing after method",true);
	}
	
	
	
	
	

}

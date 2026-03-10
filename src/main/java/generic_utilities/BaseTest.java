package generic_utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest {

	public WebDriver driver;
	@Parameters("browser")
	@BeforeClass(alwaysRun=true)
	public void openBrowser(@Optional("chrome")String browser) {
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.equals("edge")) {
			driver=new EdgeDriver(); 
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(file_utility.getPropertyData("url"));
	}
		@BeforeMethod
	public void loginToDWS() {
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(file_utility.getPropertyData("email"));
		driver.findElement(By.id("Password")).sendKeys(file_utility.getPropertyData("password"));
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}
	@AfterMethod
	public void logoutFromDWS() {
		driver.findElement(By.linkText("Log out")).click();
	}
	@AfterClass
	public void closeBrowser() {
		driver.quit();

	}

}


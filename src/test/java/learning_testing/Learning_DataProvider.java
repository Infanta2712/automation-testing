package learning_testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Learning_DataProvider {

	@DataProvider
	public String[][]loginData(){
		String[][]data=new String[4][2];
		data[0][0]="nikhil126@gmail.com";
		data[0][1]="nikhil123";
		data[1][0]="spidey223@gmail.com";
		data[1][1]="Spidey@123";
		data[2][0]="infantamendez2002@gmail.com";
		data[2][1]="fanta2712";
		data[3][0]="saravana293sk@gmail.com";
		data[3][1]="saro0102";
		return data;
		}
	@Test(dataProvider = "loginData")
	public void loginToDWS(String email,String password) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://demowebshop.tricentis.com");
        
        SoftAssert ast=new SoftAssert();
        ast.assertEquals(driver.getTitle(), "Demo Web Shop","welcome page displayed");
        
        driver.findElement(By.linkText("Log in")).click();
        ast.assertEquals(driver.getTitle().contains("Login"), true);
        driver.findElement(By.id("Email")).sendKeys("email");
        driver.findElement(By.id("Password")).sendKeys("password");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

	}

}

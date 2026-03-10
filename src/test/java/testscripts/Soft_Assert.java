package testscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assert {

	 
	@Test
	public void loginDWS() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://demowebshop.tricentis.com");
        SoftAssert ast=new SoftAssert();
        ast.assertEquals(driver.getTitle(), "facebook","welcome page displayed");
        driver.findElement(By.linkText("Log in")).click();
        ast.assertEquals(driver.getTitle().contains("Login"), true);
        driver.findElement(By.id("Email")).sendKeys("infantamendez2002@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("fanta2712");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
        WebElement element=driver.findElement(By.linkText("infantamendez2002@gmail.com"));
        Assert.assertEquals(element.isDisplayed(), true,"Logged in Successfully");
        System.out.println("Logged in successfully");
        driver.findElement(By.linkText("Log out")).click();
        driver.quit();
        ast.assertAll();

	}

}

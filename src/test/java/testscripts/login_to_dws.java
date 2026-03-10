package testscripts;

import static org.testng.Assert.assertEquals;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class login_to_dws {

	@Test(priority=1)
	public void loginToDWS()throws IOException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://demowebshop.tricentis.com");
       Assert.assertEquals(driver.getTitle(), "Demo Web Shop", "Welcome Page Displayed Successfully");
       driver.findElement(By.linkText("Log in")).click();
       Assert.assertEquals(driver.getTitle().contains("Login"), true,"Welcome Page Displayed Successfully...");
       driver.findElement(By.id("Email")).sendKeys("infantamendez2002@gmail.com");
       driver.findElement(By.id("Password")).sendKeys("fanta2712");
       driver.findElement(By.xpath("//input[@value='Log in']")).click();
       WebElement element=driver.findElement(By.linkText("infantamendez2002@gmail.com"));
       Assert.assertEquals(element.isDisplayed(), true,"Logged in Successfully");
       System.out.println("Logged in successfully");
       driver.findElement(By.linkText("Log out")).click();
       driver.quit();
        }
}



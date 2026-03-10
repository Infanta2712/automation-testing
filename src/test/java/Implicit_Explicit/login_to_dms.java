package Implicit_Explicit;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class login_to_dms {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.titleContains("Demo Web Shop"));
		if(driver.getTitle().equals("Demo Web Shop")) {
		    wait.until(ExpectedConditions.textToBe(By.linkText("Log in"),"Log in"));
	    if(loginLink.isDisplayed()) {
		           loginLink.click();
		           wait.until(ExpectedConditions.textToBe(By.linkText("Log in"),"Log in"));
		           WebElement loginLink=driver.findElement(By.linkText("Log in"));
		 if(loginLink.isDisplayed()) {
			 loginLink.click();
			 wait.until(ExpectedConditions.urlContains("login"));
			 if(driver.getCurrentUrl().contains("login")) {
				 WebElement passwordTF=driver.findElement(By.id("Password"));
				 WebElement loginButton=driver.findElement(By.xpath("//input[@value='Log in]"));
				 if(emailTF.isDisplayed(){
					 emailTF.sendKeys("hjjkkkk@gmail.com");
				 }
				 if(passwordTF.isDisplayed()) {
					 
				 }
					 }
		 }
		          
		

	}

}

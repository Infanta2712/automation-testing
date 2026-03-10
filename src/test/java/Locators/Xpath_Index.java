package Locators;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Index {

	public static void main(String[] args) throws InterruptedException{
	   WebDriver  driver=new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.get("https://demowebshop.tricentis.com/");
	   Thread.sleep(3000);
	   driver.findElement(By.xpath("//a[text()='Register']")).click();
	   WebElement element=driver.findElement(By.xpath("//h1[text()='Register']"));
	   if(element.getText().equals("Register")) {
		   System.out.println("Register page displayed succesfully..");
		   driver.findElement(By.xpath("//input[@name='Gender'])[1]")).click();
		   driver.findElement(By.xpath("//input[@type='text])[3]")).sendKeys("vijay");
		   driver.findElement(By.xpath("//input[@type='text])[5]")).sendKeys("vijay@gmail.com");
		   driver.findElement(By.xpath("//input[@type='password'])[1]")).sendKeys("vijay123");
		   driver.findElement( By.id("register-button")).click();
	   }
	   else {
		   System.out.println("invalid page displayed");
	   }
	}


		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		  
		  
		   
	   }
	   
	   

	}

}

package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator_name {

	public static void main(String[] args)throws InterruptedException {
	   WebDriver driver=new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.get("https://www.instagram.com");
	   Thread.sleep(60000);
	   driver.findElement(By.name("username")).sendKeys("infantamendez2002@gmail.com");
	   driver.findElement(By.id("password")).sendKeys("ajkleo");
	   driver.quit();
	   
	   

	}

}

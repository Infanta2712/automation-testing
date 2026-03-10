package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_attribute {

	public static void main(String[] args)throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.facebook.com/");
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@placeholder='Email address or phone number']")).sendKeys("9150771946");
		 Thread.sleep(7000);
		 driver.findElement(By.xpath("//input[@type='password']")).sendKeys("ram@123");
		 Thread.sleep(4000);
		 driver.findElement(By.xpath("//button[@name='login']")).click();
		 driver.quit();
	

	}

}

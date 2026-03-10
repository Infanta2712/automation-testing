package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_attribute_contains {

	public static void main(String[] args)throws InterruptedException {
		  WebDriver driver=new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://www.facebook.com/");
		  Thread.sleep(2000);
		  // xpath by attribute contains
		  driver.findElement(By.xpath("//input[contains(@placeholder,'Email')]")).sendKeys("ram@gmail.com");
		  Thread.sleep(2000);
		  //xpath by text contains
		  driver.findElement(By.xpath("//a[contains(text().'Forgot')]")).click();		  
		  
		  }

}

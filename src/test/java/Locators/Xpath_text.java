package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_text {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		WebElement element=driver.findElement(By.xpath("//h1[text()='Register']"));
		if(element.getText().equals("Register")) {
			System.out.println("Register Page Displayed successfully.. ");
		}
		else {
			System.out.println("invalid page displayed");
		}
		
		
		

	}

}

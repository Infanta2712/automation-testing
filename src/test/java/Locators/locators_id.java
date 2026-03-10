package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators_id {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.Instagram.com");
		Thread.sleep(5000);
		By id=By.id("email");
		WebElement emailTextField=driver.findElement(id);
		emailTextField.sendKeys("infantamendez2002@gmail.com");
		

	}

}

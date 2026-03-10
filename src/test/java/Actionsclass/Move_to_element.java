package Actionsclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Move_to_element {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement electronics=driver.findElement(By.xpath("//span[text()='Electronics']"));
		Actions action=new Actions(driver);
		action.moveToElement(electronics).perform();
		Thread.sleep(2000);
		WebElement laptopAccessories=driver.findElement(By.linkText("Laptop Accessories"));
		action.moveToElement(laptopAccessories).perform();
		Thread.sleep(2000);
		WebElement mouse=driver.findElement(By.linkText("Mouse"));
		action.moveToElement(mouse).perform();
		Thread.sleep(2000);
		action.click().perform();
		
	}

}

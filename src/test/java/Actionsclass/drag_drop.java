package Actionsclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class drag_drop {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		Thread.sleep(2000);
		WebElement drag=driver.findElement(By.id("box6"));
		
		WebElement drop=driver.findElement(By.id("box106"));
		Actions action=new Actions(driver);
		action.dragAndDrop(drag, drop).perform();
		Thread.sleep(2000);
		WebElement drop2=driver.findElement(By.id("box3"));
		WebElement drag2=driver.findElement(By.id("box103"));
		action.dragAndDrop(drop2, drag2).perform();
		
		
		
		
		

	}

}

package Window_handle;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class window_popup {

	public static void main(String[] args)
		Thread.sleep(null);
		driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
		for(int i=1;i<6;i++)
		{
			driver.findElement(By.xpath("(//div[@class='KzDlHZ'])["+i+"]")).click();
			
		}
		String parentWindowId=driver.getWindowHandle();
		Set<String>allWindowID=driver.getWindowHandles();
		allWindowID.remove(parentWindowId);
		
				
		
		
		
		

	}

}

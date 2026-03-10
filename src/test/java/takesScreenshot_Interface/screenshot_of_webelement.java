package takesScreenshot_Interface;

import java.io.File;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshot_of_webelement {

	public static void main(String[] args)throws InterruptedException, IOException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window();
		driver.get("https://www.facebook.com/");
		
		
		Thread.sleep(2000);
		WebElement element=driver.findElement(By.xpath("//div [@class='_6luv_52jv']"));
		File source=element.getScreenshotAs(OutputType.FILE);
		File destination=new File("/.src/test/resources/screenshots/instagram.png");
		try {
			FileHandler.copy(source, destination);
		}
		catch(IOException e)
		
		{
			e.printStackTrace();			
		}
		driver.quit();
		

	}

}

package takesScreenshot_Interface;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class flipkart_screenshot {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement element=driver.findElement(By.xpath("//header[@class='3E0Q5Q']"));
		File source=element.getScreenshotAs(OutputType.FILE);
		File destination=new File("/.src/test/resources/screenshots/flipkartheader.png");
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

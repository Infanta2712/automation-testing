package takesScreenshot_Interface;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;



public class Screenshot_of_Webpage {

	public static void main(String[] args)throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		//type cast the driver into takesScreenshot interface
		TakesScreenshot ts= (TakesScreenshot) driver;
		//call the method to take the screenshot
		File source=ts.getScreenshotAs(OutputType.FILE);
		//create a file in main memory to store the screenshot
		File destination=new File("./src/test/resources/screenshots/instagram.png");
		//copy the screenshot from ram to main MemoRY
		FileHandler.copy(source, destination);
		driver.quit();

	}

}


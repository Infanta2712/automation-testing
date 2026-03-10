package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe_practice {

	public static void main(String[] args) {
		
           WebDriver driver=new ChromeDriver();
           
   		driver.manage().window().maximize();
   		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
   		driver.get("https://www.hyrtutorials.com/");
   		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='frm2']")));
   		driver.findElement(By.xpath("input[@id='name']")).sendKeys("hggfffgfhhg");
   		
	}
}
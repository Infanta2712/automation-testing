package AutoSuggestion;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class find_elements {

	public static void main(String[] args)throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://flipkart.com/");
			Thread.sleep(3000);
			driver.findElement(By.name("q")).sendKeys("mobile");
			Thread.sleep(4000);
			List<WebElement> elements=driver.findElements(By.xpath("//li[@class='_3D869a']"));
			for(WebElement element:elements) {
				
				if(element.getText().equals("vivo mobile 5g")) {
					element.click();
					break;
				}
			}
	}

}

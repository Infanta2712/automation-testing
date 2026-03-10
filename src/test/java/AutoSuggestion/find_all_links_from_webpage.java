package AutoSuggestion;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class find_all_links_from_webpage {

	public static void main(String[] args) {
		WebDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		List<WebElement> elements=driver.findElements(By.xpath("//a"));
		System.out.println(elements.size());
		for(WebElement element:elements) {
			System.out.println(element.getText());
		}
		driver.quit();

	}

}

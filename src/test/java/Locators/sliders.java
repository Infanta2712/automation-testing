package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class sliders {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//classname
		driver.get("http://www.automationpractice.pl/index.php");
		int slide=driver.findElements(By.className("homeslider-container")).size();
		System.out.println(slide);	
		//tagname
	    int links=driver.findElements(By.tagName("a")).size();
	    System.out.println(links);

	}

}

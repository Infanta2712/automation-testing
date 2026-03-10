package Locators;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class css_se {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		//tag-id
		//driver.findElement(By.cssSelector("input#email")).sendKeys("fanta@gmail.com");
		//tag-class
		//driver.findElement(By.cssSelector("input.inputtext")).sendKeys("abcd@gmail.com");
		//tag-attribute
		//driver.findElement(By.cssSelector("input[name=email]")).sendKeys("abc@gmail.com");
        //tag-class-attribute
		driver.findElement(By.cssSelector("input.inputtext[name=email]")).sendKeys("hari@gmail.com");
		driver.findElement(By.cssSelector("input.inputtext[id=pass]")).sendKeys("hari");
	}

}

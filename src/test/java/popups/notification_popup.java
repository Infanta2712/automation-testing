package popups;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class notification_popup {

	public static void main(String[] args) {
		//create an object of chromeoptions class
		ChromeOptions option=new ChromeOptions();
		//call the addarguments method and pass the argument to handle notification popup
		option.addArguments("--disable-notifications");
		//pass the reference variable to chromedriver constructor
		//option.addArguments("--start-maximized");
		//it will maximize the browser
		//option.addArguments("--incognito");
		//it will open the browser in incognito mode
		//option.addArguments("--headless");
		WebDriver driver=new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.easemytrip.com/");
		

	}

}

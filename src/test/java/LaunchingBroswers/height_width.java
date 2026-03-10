package LaunchingBroswers;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
 

public class height_width {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		Options opt=driver.manage();
		Window win=opt.window();
		Dimension size=win.getSize();
		int  Height=size.getHeight();
		System.out.println(Height);
		int Width=size.getWidth();
		System.out.println(Width);
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		driver.manage().window().fullscreen();
		driver.manage().window().setSize(new Dimension(300,200));
		Point position=driver.manage().window().getPosition();
		System.out.println(position);
		System.out.println(position.getX());
		System.out.println(position.getY());
		Thread.sleep(3000);
		driver.manage().window().setPosition(new Point(200,300));
		driver.quit();
		
		
		
		

	}

}

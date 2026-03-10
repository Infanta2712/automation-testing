

	package testscripts;

	import java.io.File;
	import java.io.IOException;
	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.io.FileHandler;
	import org.testng.annotations.Test;

	public class cart_test{

	    @Test(priority = 1)
	    public void addToCart() throws IOException {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("nandhiniravi1200@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("Nandhini23#");
	        driver.findElement(By.xpath("//input[@value='Log in']")).click();

	        driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);
	        driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/ancestor::div[@class='details']/descendant::input")).click();
	        driver.findElement(By.partialLinkText("Shopping")).click();

	        // Take Screenshot
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File("./src/test/resources/screenshots/addToCart.png");
	        FileHandler.copy(src, dest);

	        driver.findElement(By.linkText("Log out")).click();
	        driver.quit();
	    }

	    @Test(priority = 2)
	    public void updateCart() throws IOException {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("nandhiniravi1200@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("Nandhini23#");
	        driver.findElement(By.xpath("//input[@value='Log in']")).click();

	        driver.findElement(By.partialLinkText("Shopping")).click();
	        WebElement element = driver.findElement(By.xpath("//input[contains(@name,'itemquantity')]"));
	        element.clear();
	        element.sendKeys("5");
	        driver.findElement(By.name("updatecart")).click();

	        // Take Screenshot
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File("./src/test/resources/screenshots/updateCart.png");
	        FileHandler.copy(src, dest);

	        driver.findElement(By.linkText("Log out")).click();
	        driver.quit();
	    }

	    @Test(priority = 3)
	    public void removeFromCart() throws IOException {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("nandhiniravi1200@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("Nandhini23#");
	        driver.findElement(By.xpath("//input[@value='Log in']")).click();

	        driver.findElement(By.partialLinkText("Shopping")).click();
	        driver.findElement(By.name("removefromcart")).click();
	        driver.findElement(By.name("updatecart")).click();

	        // Take Screenshot
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File("./src/test/resources/screenshots/removeFromCart.png");
	        FileHandler.copy(src, dest);

	        driver.findElement(By.linkText("Log out")).click();
	        driver.quit();
	    }
	}
	     

	}

}

package learning_testing;

import java.io.File;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.DataProvider;



public class flipkart_screenshot{
		@DataProvider
		public String[] searchdata() {
			String[][]product = new String[30];
			product[0][0]="smartphones";
			product[][1]="Laptops";
			product[][2]="Smart Watches";
			product[][3]="Wireless Earbuds";
			product[][4]="Powerbanks";
			product[][5]="Bluetooth speakers";
			product[][6]=" Tablets";
			product[][7]="Smart TV";
			product[][8]="DSLR cameras";
			product[][9]="Refrigerator";
			product[][10]="Washing machine";
			product[][11]="Air conditoners";
			product[][12]="microwave oven";
			product[][13]="Water purifiers ";
			product[][14]="Induction cooktops";
			product[][15]="Vaccum cleaners";
			product[][16]="Mixer grinders";
			product[][17]="Coffee Makers";
			product[][18]="Room heaters";
			product[][19]="Sneakers";
			product[][20]="Watches";
			product[][21]="Sunglasses";
			product[][22]="Handbags";
			product[][23]="Ethnic wears";
			product[][24]="Western wears";
			product[][25]="Sportswear";
			product[][26]="Jewelry";
			product[][27]="Wallets";
			product[][28]="perfumes";
			product[][29]="protein powders";
			
						return product;
			
		}
		
		@Test(dataProvider = "searchdata")
		
		public void flipkart(String product) throws IOException {
		   
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://www.flipkart.com/");
			
			driver.findElement(By.name("q")).sendKeys(product,Keys.ENTER);
			TakesScreenshot ts = (TakesScreenshot) driver;
			   File src = ts.getScreenshotAs(OutputType.FILE);
			   File dest = new File("./src/test/resources/screenshots/Flipakart"+product+".png");
			   FileHandler.copy(src, dest);
			   driver.quit();
			
		    
		}
		
		
		
		

		

	}
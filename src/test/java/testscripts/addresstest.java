package testscripts;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.io.FileHandler;

public class addresstest {
    
    @Test(priority = 1)
    public void addAddress() throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://demowebshop.tricentis.com");
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("nandhiniravi1200@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Nandhini23#");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        driver.findElement(By.linkText("nandhiniravi1200@gmail.com")).click();
        driver.findElement(By.linkText("Addresses")).click();
        driver.findElement(By.xpath("//input[@value='Add new']")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.id("Address_FirstName"));
        js.executeScript("arguments[0].scrollIntoView(true);", element);

        driver.findElement(By.id("Address_FirstName")).sendKeys("Baskar");
        driver.findElement(By.id("Address_LastName")).sendKeys("Suriya");
        driver.findElement(By.id("Address_Email")).sendKeys("baskar@gmail.com");

        WebElement countryElement = driver.findElement(By.id("Address_CountryId"));
        Select sel = new Select(countryElement);
        sel.selectByVisibleText("India");

        driver.findElement(By.id("Address_City")).sendKeys("Chennai");
        driver.findElement(By.id("Address_Address1")).sendKeys("Vadaapalani");
        driver.findElement(By.id("Address_ZipPostalCode")).sendKeys("600042");
        driver.findElement(By.id("Address_PhoneNumber")).sendKeys("9865321457");

        driver.findElement(By.xpath("//input[@value='Save']")).click();

        WebElement screenshotElement = driver.findElement(By.xpath("//strong[text()='Baskar Suriya']/ancestor::div[@class='section address-item']"));
        js.executeScript("arguments[0].scrollIntoView(true);", screenshotElement);

        File src = screenshotElement.getScreenshotAs(OutputType.FILE);
        File dest = new File("./src/test/resources/screenshots/addAddress.png");
        FileHandler.copy(src, dest);

        driver.findElement(By.linkText("Log out")).click();
        driver.quit();
    }

    @Test(priority = 2)
    public void updateAddress() throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://demowebshop.tricentis.com");
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("nandhiniravi1200@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Nandhini23#");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        driver.findElement(By.linkText("nandhiniravi1200@gmail.com")).click();
        driver.findElement(By.linkText("Addresses")).click();

        WebElement editElement = driver.findElement(By.xpath("//strong[text()='Baskar Suriya']/ancestor::div[@class='section address-item']//input[@value='Edit']"));
        editElement.click();

        driver.findElement(By.id("Address_PhoneNumber")).clear();
        driver.findElement(By.id("Address_PhoneNumber")).sendKeys("9865321457");
        driver.findElement(By.xpath("//input[@value='Save']")).click();

        WebElement updatedElement = driver.findElement(By.xpath("//strong[text()='Baskar Suriya']/ancestor::div[@class='section address-item']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", updatedElement);

        File src = updatedElement.getScreenshotAs(OutputType.FILE);
        File dest = new File("./src/test/resources/screenshots/updateAddress.png");
        FileHandler.copy(src, dest);

        driver.findElement(By.linkText("Log out")).click();
        driver.quit();
    }

    @Test(priority = 3)
    public void removeAddress() throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://demowebshop.tricentis.com");
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("nandhiniravi1200@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Nandhini23#");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        driver.findElement(By.linkText("nandhiniravi1200@gmail.com")).click();
        driver.findElement(By.linkText("Addresses")).click();

        WebElement removeElement = driver.findElement(By.xpath("//strong[text()='Baskar Suriya']/ancestor::div[@class='section address-item']//input[@value='Delete']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", removeElement);
        removeElement.click();

        driver.switchTo().alert().accept();

        driver.findElement(By.linkText("Log out")).click();
        driver.quit();
    }
}	
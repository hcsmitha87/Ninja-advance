package Advance;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
public class productcreation {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		Random rand = new Random();
		int random = rand.nextInt(2000);
		
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys("testingproduct"+random);
		WebElement pc = driver.findElement(By.xpath("//select[@name='productCategory']"));
				Select s= new Select(pc);
		s.selectByVisibleText("Electronics");
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys("2");
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys("2000");
		
	WebElement sv = driver.findElement(By.xpath("//select[@name='vendorId']"));
		
		Select s1= new Select(sv);
		s1.selectByVisibleText("Vendor_31733 - (Electronics)");
//s1.selectByVisibleText("Vendor_68300 - (Electronics)");
driver.findElement(By.xpath("//button[text()='Add']")).click();
WebElement message = driver.findElement(By.xpath("//div[@role='alert']"));
WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
wait.until(ExpectedConditions.visibilityOf(message));
String msg=message.getText();
System.out.println(msg);
if (msg.contains("testingproduct")) {
	System.out.println("product created successfully");
}
else {
	System.out.println("product is not created successfully");
}
WebElement usericon=driver.findElement(By.xpath("//div[@class='user-icon']"));
Actions act= new Actions(driver);

act.moveToElement(usericon).click().perform();
driver.findElement(By.xpath("//div[text()='Logout ']")).click();
driver.close();
		
	}

}

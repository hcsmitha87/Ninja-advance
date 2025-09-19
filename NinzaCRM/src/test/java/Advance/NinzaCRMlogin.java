package Advance;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class NinzaCRMlogin {

	public static void main(String[] args) throws InterruptedException {
		//WebDriver driver = new EdgeDriver();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("NinzaTested");
		WebElement Tragersize = driver.findElement(By.name("targetSize"));
		Tragersize.clear();
		Tragersize.sendKeys("2");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		Thread.sleep(2000);
		WebElement message = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(message));
		
		String msg=message.getText();
		System.out.println(msg);
		if (msg.contains("NinzaTested")) {
			System.out.println("campain created successfully");
		}
		else {
			System.out.println("campain is not created successfully");
		}
		WebElement usericon=driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
	
		act.moveToElement(usericon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
	}
}
		
		
		
			
		
		
	




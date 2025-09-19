package implementationOfPropAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;


import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class NinzaCRMlogin {

	public static void main(String[] args) throws InterruptedException, IOException {
		FileInputStream file = new FileInputStream("./src\\test\\resources\\CommonData.properties");
		Properties prop= new Properties();
prop.load(file);
String BROWSER = prop.getProperty("browser");
String URL = prop.getProperty("url");
String USERNAME = prop.getProperty("username");
String PASSWORD = prop.getProperty("password");

WebDriver driver=null;
if(BROWSER.equals("edge")) {
	driver=new EdgeDriver();
}
if(BROWSER.equals("chrome")) {
	driver=new ChromeDriver();
}
else if(BROWSER.equals("Firefox")) {
	driver=new FirefoxDriver();
}

		
		driver.manage().window().maximize();
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\E29test.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("campaign");
	 String CAMPAIGNNAME = sh.getRow(1).getCell(2).getStringCellValue();
	 String TARGERSIZE = sh.getRow(1).getCell(3).getStringCellValue();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNNAME);
		WebElement Tragersize = driver.findElement(By.name("targetSize"));
		Tragersize.clear();
		Tragersize.sendKeys(TARGERSIZE);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		Thread.sleep(2000);
		WebElement message = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(message));
		
		String msg=message.getText();
		System.out.println(msg);
		if (msg.contains(CAMPAIGNNAME)) {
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
		
		
		
			
		
		
	




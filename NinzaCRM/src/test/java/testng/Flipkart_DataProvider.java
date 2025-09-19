package testng;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Flipkart_DataProvider {
	@Test(dataProvider="productdetails")
	public void login(String productname) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.className("Pke_EE")).sendKeys(productname);
		driver.findElement(By.tagName("svg")).click();
		String price = driver.findElement(By.xpath("//div[@class='Nx9bqj _4b5DiR']")).getText();
		System.out.println("Price of the product =" + price);
		driver.quit();
	}
	@DataProvider
	public Object[][] productdetails() throws EncryptedDocumentException, IOException{
		FileInputStream fis= new FileInputStream("C:\\Users\\shwet\\Desktop\\ProductDetails.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		int rowcount= sh.getLastRowNum();
		Object[][]objarr=new Object[rowcount][1];
		for(int i=0;i<rowcount;i++) {
			objarr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
			
		}
		return objarr;
		
	}

}

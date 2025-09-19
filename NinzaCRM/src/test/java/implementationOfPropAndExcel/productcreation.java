package implementationOfPropAndExcel;

import java.io.IOException;
import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.ExcelUtility;
import genericUtility.PropertiesFile;
import genericUtility.WebDriverUtility;
import genericUtility.javautility;
import pomclasses.CreateProductPage;
import pomclasses.HomePage;
import pomclasses.LoginPage;

public class productcreation {

	public static void main(String[] args) throws InterruptedException, IOException {
		PropertiesFile plib = new PropertiesFile();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		javautility jlib = new javautility();
		// Reading data from properties
		String BROWSER = plib.togetDatafromPropertiesFile("browser");
		String URL = plib.togetDatafromPropertiesFile("url");
		String USERNAME = plib.togetDatafromPropertiesFile("username");
		String PASSWORD = plib.togetDatafromPropertiesFile("password");
		// Reading data from Excel
		String PRODUCTNAME = elib.toReadDataFromExcelFile("Product", 1, 2);
		String QUANTITY = elib.toReadDataFromExcelFile("Product", 1, 3);
		String PRICEPERUNIT = elib.toReadDataFromExcelFile("Product", 1, 4);
		String CATEGORY = elib.toReadDataFromExcelFile("Product", 1, 5);
		String VENDOR = elib.toReadDataFromExcelFile("Product", 1, 6);

		WebDriver driver = null;
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("Firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		wlib.waitforpageToload(driver);
		driver.get(URL);
		int random = jlib.getRandomNumber();
		// Login
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBTN().click();
		// Homepage
		HomePage hp = new HomePage(driver);
		hp.getProducts().click();
		// CreateProductpage
		CreateProductPage cpp = new CreateProductPage(driver);
		cpp.getAddproduct().click();
		cpp.getProductname().sendKeys(PRODUCTNAME + random);
		WebElement pc = cpp.getProductCategory();
		wlib.selectbyText(CATEGORY, pc);
		cpp.getQuantity().clear();
		cpp.getQuantity().sendKeys(QUANTITY);
		cpp.getPrice().clear();
		cpp.getPrice().sendKeys(PRICEPERUNIT);
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement sv = cpp.getVendorId();
		wlib.selectbyText(VENDOR, sv);
		cpp.getAddproductbtn().click();
		WebElement message = hp.getToastmsg();
		wlib.waitforVisibilityOfElement(driver, message);
		String msg = message.getText();
		System.out.println(msg);
		if (msg.contains(PRODUCTNAME)) {
			System.out.println("product created successfully");
		} else {
			System.out.println("product is not created successfully");
		}
		WebElement usericon = hp.getUsericon();

		wlib.DoubleClickOnWebElement(driver, usericon);
		hp.getLogout();
		driver.close();

	}

}

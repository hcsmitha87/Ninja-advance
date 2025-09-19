package implementationOfPropAndExcel;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.ExcelUtility;
import genericUtility.PropertiesFile;
import genericUtility.WebDriverUtility;
import genericUtility.javautility;
import pomclasses.CreateCampaignPage;
import pomclasses.HomePage;
import pomclasses.LoginPage;

public class createcampaingexpecteddate {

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
		String CAMPAIGNNAME = elib.toReadDataFromExcelFile("campaign", 1, 2);
		String TARGERSIZE = elib.toReadDataFromExcelFile("campaign", 1, 3);
		String STATUS = elib.toReadDataFromExcelFile("campaign", 1, 4);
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

		// Login
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBTN().click();
		// Homepage
		HomePage hp = new HomePage(driver);
		hp.getCreatecampaign().click();
		// createCampaign
		CreateCampaignPage cmp = new CreateCampaignPage(driver);
		cmp.getCampaignname().sendKeys(CAMPAIGNNAME);
		cmp.getTargetSize().clear();
		cmp.getTargetSize().sendKeys(TARGERSIZE);
		cmp.getCampaignStatus().sendKeys(STATUS);
		cmp.getExpectedDate().sendKeys(jlib.togetRequiredDate(30));
		cmp.getCreatecampaignbtn().click();
		WebElement message = hp.getToastmsg();
		wlib.waitforVisibilityOfElement(driver, message);
		String msg = message.getText();
		System.out.println(msg);
		if (msg.contains(CAMPAIGNNAME)) {
			System.out.println("campain created successfully");
		} else {
			System.out.println("campain is not created successfully");
		}
		WebElement usericon = hp.getUsericon();
		wlib.DoubleClickOnWebElement(driver, usericon);
		hp.getLogout();
		driver.close();
	}
}
package campaign;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.Baseclass;
import pomclasses.CreateCampaignPage;
import pomclasses.HomePage;

@Listeners(listnerUtility.ListenerImplementation.class)
public class campaignTest extends Baseclass{
	@Test(groups="smoke")
public void CreateCampaignTest() throws IOException {
	
		// Reading data from Excel
		String CAMPAIGNNAME = elib.toReadDataFromExcelFile("campaign", 1, 2);
		String TARGERSIZE = elib.toReadDataFromExcelFile("campaign", 1, 3);
		
		// Homepage
		HomePage hp = new HomePage(driver);
		hp.getCreatecampaign().click();
		
		// createCampaign
		CreateCampaignPage cmp = new CreateCampaignPage(driver);
		cmp.getCampaignname().sendKeys(CAMPAIGNNAME);
		cmp.getTargetSize().clear();
		cmp.getTargetSize().sendKeys(TARGERSIZE);
		cmp.getCreatecampaignbtn().click();
		
		WebElement message = hp.getToastmsg();
		wlib.waitforVisibilityOfElement(driver, message);
		String msg = message.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Campaign "+CAMPAIGNNAME+" Successfully Added");
		
	}
	@Test(groups="integration")
public void CreateCampaignewithstatusTest() throws EncryptedDocumentException, IOException {
	
	// Reading data from Excel
	String CAMPAIGNNAME = elib.toReadDataFromExcelFile("campaign", 1, 2);
	String TARGERSIZE = elib.toReadDataFromExcelFile("campaign", 1, 3);
	String STATUS = elib.toReadDataFromExcelFile("campaign", 1, 4);
	
	// Homepage
	HomePage hp = new HomePage(driver);
	hp.getCreatecampaign().click();
	// createCampaign
	CreateCampaignPage cmp = new CreateCampaignPage(driver);
	cmp.getCampaignname().sendKeys(CAMPAIGNNAME);
	cmp.getTargetSize().clear();
	cmp.getTargetSize().sendKeys(TARGERSIZE);
	cmp.getCampaignStatus().sendKeys(STATUS);
	cmp.getCreatecampaignbtn().click();
	
	WebElement message = hp.getToastmsg();
	wlib.waitforVisibilityOfElement(driver, message);
	String msg = message.getText();
	System.out.println(msg);
	Assert.assertEquals(msg,"Campaign "+CAMPAIGNNAME+" Successfully Added");
}
@Test(groups="smoke")
public void CreateCampaigneexpecteddateTest() throws IOException {
	
	// Reading data from Excel
	String CAMPAIGNNAME = elib.toReadDataFromExcelFile("campaign", 1, 2);
	String TARGERSIZE = elib.toReadDataFromExcelFile("campaign", 1, 3);
	String STATUS = elib.toReadDataFromExcelFile("campaign", 1, 4);
	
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
	Assert.assertEquals(msg,"Campaign "+CAMPAIGNNAME+" Successfully Added");
}
}


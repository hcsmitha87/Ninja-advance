package product;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.Baseclass;
import pomclasses.CreateProductPage;
import pomclasses.HomePage;

@Listeners(listnerUtility.ListenerImplementation.class)
public class ProductTest extends Baseclass{
	@Test
	public void CreateProductTest() throws IOException {

	// Reading data from Excel
	String PRODUCTNAME = elib.toReadDataFromExcelFile("Product1", 1, 2);
	String QUANTITY = elib.toReadDataFromExcelFile("Product1", 1, 3);
	String PRICEPERUNIT = elib.toReadDataFromExcelFile("Product1", 1, 4);
	String CATEGORY = elib.toReadDataFromExcelFile("Product1", 1, 5);
	String VENDOR = elib.toReadDataFromExcelFile("Product1", 1, 6);
	String productName = PRODUCTNAME + jlib.getRandomNumber();
	
	// Homepage
	HomePage hp = new HomePage(driver);
	hp.getProducts().click();
	
	// CreateProductpage
	CreateProductPage cpp = new CreateProductPage(driver);
	cpp.getAddproduct().click();
	cpp.getProductname().sendKeys(productName);
	WebElement pc = cpp.getProductCategory();
	wlib.selectbyText(CATEGORY, pc);
	cpp.getQuantity().clear();
	cpp.getQuantity().sendKeys(QUANTITY);
	cpp.getPrice().clear();
	cpp.getPrice().sendKeys(PRICEPERUNIT);
    WebElement sv =cpp.getVendorId();
    wlib.selectbyText(VENDOR, sv);
   
	cpp.getAddproductbtn().click();
	WebElement message = hp.getToastmsg();
	wlib.waitforVisibilityOfElement(driver, message);
	String msg = message.getText();
	System.out.println(msg);
	Assert.assertEquals(msg, "Product " +productName+ " Successfully Added");
	}
}

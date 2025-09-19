package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
@Test
	public void sample() {
	String ExpectedResult="fb";
	WebDriver driver= new ChromeDriver();
	driver.get("https://de-de.facebook.com/");
	String ActualResult=driver.getTitle();
	Assert.assertEquals(ActualResult, ExpectedResult);
	System.out.println("hello");
	System.out.println("hello");
}
}

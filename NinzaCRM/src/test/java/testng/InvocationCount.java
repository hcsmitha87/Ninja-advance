package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCount {
	@Test(invocationCount=5)
public void sample() {
	WebDriver driver = new ChromeDriver();
driver.get("https://de-de.facebook.com/");
Reporter.log("Login Done", true);
driver.quit();
}
}

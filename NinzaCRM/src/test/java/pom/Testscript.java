package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testscript {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		StaleElementRefrenceWithPom lp = new StaleElementRefrenceWithPom(driver);
		lp.getUN().sendKeys("shc");
		lp.getPWD().sendKeys("12345");
		driver.navigate().refresh();
		lp.getUN().sendKeys("hcs");
		lp.getPWD().sendKeys("12345");
		

	}

}

package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;

public class WebDriverUtility {
	public void waitforpageToload(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void waitforVisibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	public void WindowMaximize(WebDriver driver) {
		driver.manage().window().maximize();
}
	
	public void WindowMinimize(WebDriver driver) {
		driver.manage().window().minimize();
}
	public void FullScreen(WebDriver driver) {
		driver.manage().window().fullscreen();
}
	public Dimension windowSize(WebDriver driver) {
		return driver.manage().window().getSize();
}
	public Point windowposition(WebDriver driver) {
		return driver.manage().window().getPosition();
}
	public void Navigateback(WebDriver driver) {
		driver.navigate().back();
}
	public void Navigateforwad(WebDriver driver) {
		driver.navigate().forward();
}
	public void Refresh(WebDriver driver) {
		driver.navigate().refresh();
}
	public void navigateto(WebDriver driver, String url) {
		driver.navigate().to(url);
}
	public String Title(WebDriver driver) {
		return driver.getTitle();
	}
	
	public void SetSize(WebDriver driver, int ht, int wd) {
		driver.manage().window().setSize(new Dimension(ht,wd));
}
	public void SetPosition(WebDriver driver,int x, int y ) {
		driver.manage().window().setPosition(new Point(x,y));
	}
	
	public String Url(WebDriver driver) {
		return driver.getTitle();
		
	}
	public String currentUrl(WebDriver driver) {
		return driver.getCurrentUrl();
		
	}
	public String sourcecode(WebDriver driver) {
		return driver.getPageSource();
		
	}
	public void SwitchToframe(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	public void SwitchToframe(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}
	public void SwitchToframe(WebDriver driver, String nameorid) {
		driver.switchTo().frame(nameorid);
	}
	public void close(WebDriver driver) {
		driver.close();
	}
	public void quit(WebDriver driver) {
		driver.quit();
	}
	
	public void selectbyIndex(WebElement element, int index) { 
		Select sel = new Select(element); 
		sel.selectByIndex(index);
		}
	
		public void selectbyValue(WebElement element, String value) { 
			Select sel = new Select(element); 
			sel.selectByValue(value);
			} 
		public void selectbyText(String text, WebElement element) { 
			Select sel = new Select(element);
			sel.selectByVisibleText(text); 
			}
	
	public void mouseHoverOnWebElement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void ClickHoverOnWebElement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	public void DoubleClickOnWebElement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}
	public void RightClickOnWebElement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}
	public void SwitchToWindow(WebDriver driver) {
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		child.remove(parent);
		for (String id:child) {
			driver.switchTo().window(id);
		}
	}
		public void TakesScreenShot(WebDriver driver, String Filename) throws IOException {
			TakesScreenshot ts= (TakesScreenshot)driver;
			File temp= ts.getScreenshotAs(OutputType.FILE);
			File perm= new File("./folder" +Filename+".png");
			FileHandler.copy(temp,  perm);
		}
			
		public void switchToAlertandAccept(WebDriver driver) {
			driver.switchTo().alert().accept();
		}
		public void switchToAlertandDismiss(WebDriver driver) {
			driver.switchTo().alert().dismiss();
		}
		public void switchToAlertandgetText(WebDriver driver) {
			driver.switchTo().alert().getText();
		}
		public void switchToAlertandSendkeys(WebDriver driver, String Text) {
			driver.switchTo().alert().sendKeys(Text);
		}
		

}

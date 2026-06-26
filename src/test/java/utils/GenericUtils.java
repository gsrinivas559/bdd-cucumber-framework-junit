package utils;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class GenericUtils {

	public WebDriver driver;
	
	public GenericUtils(WebDriver driver) {
		this.driver = driver;
	}
	public void switchToChildWindow() {
		Set<String> allWindowHandles = driver.getWindowHandles();
		Iterator<String> windows = allWindowHandles.iterator();
		String parentWindow = windows.next();
		String childWindow = windows.next();
		driver.switchTo().window(childWindow);
	}
	
	public String getTitle() {
		return driver.getTitle();
	}
}

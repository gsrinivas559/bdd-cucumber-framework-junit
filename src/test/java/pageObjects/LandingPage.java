package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	
	public WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		this.driver = driver;
	}
	
	private static final By search = By.xpath("//input[@type='search']");
	private static final By productName = By.cssSelector("h4.product-name");
	private static final By topDeals = By.linkText("Top Deals");
	private static final By increment = By.cssSelector("a.increment");
	private static final By addToCart = By.xpath("//button[text()='ADD TO CART']");
	
	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}

	public String getProductName() {
		return driver.findElement(productName).getText();
	}
	
	public void selectTopDealsPage() {
		driver.findElement(topDeals).click();
	}
	
	public void incrementQuantity(int quantity) {
		int i = quantity-1;
		while(i > 0) {
			driver.findElement(increment).click();
			i--;
		}
	}
	
	public void addToCart() {
		driver.findElement(addToCart).click();
	}
	
	
}

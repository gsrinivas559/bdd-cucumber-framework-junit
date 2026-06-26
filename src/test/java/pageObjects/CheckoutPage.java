package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

public WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
	}
	
	private static final By cart = By.cssSelector("img[alt='Cart']");
	private static final By proceedToCheckout = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
	private static final By apply = By.cssSelector(".promoBtn");
	private static final By placeOrder = By.xpath("//button[text()='Place Order']");
	private static final By productName = By.cssSelector("p.product-name");
	
	public void checkoutItems() {
		driver.findElement(cart).click();
		driver.findElement(proceedToCheckout).click();
	}
	
	public String getProductName() {
		return driver.findElement(productName).getText();
	}
	
	public boolean verifyPromoBtn() {
		return driver.findElement(apply).isDisplayed();
	}
	
	public boolean verifyPlaceOrder() {
		return driver.findElement(placeOrder).isDisplayed();
	}
}

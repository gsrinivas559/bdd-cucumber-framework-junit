package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContextSetup;


public class LandingPageStepDefinition {

	public WebDriver driver;
	public String landingPageProductName;
	TestContextSetup testContextSetup;
	LandingPage landingPage;
	
	public LandingPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
	}
	
	@Given("User is on GreenKart landing Page")
	public void user_is_on_green_kart_landing_page() throws Exception {
		//driver invoking is automatically taken care by this class constructor internally inside TestContextSetup constructor
		Assert.assertTrue(testContextSetup.genericUtils.getTitle().contains("GreenKart"));
	}
	
	@When("^user searched with shortname (.+) and extracted actual name of product$")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws Exception {
		landingPage.searchItem(shortName);
		Thread.sleep(2000);
		testContextSetup.landingPageProductName = landingPage.getProductName().split("-")[0].trim();
		System.out.println("LandingPageProductName: "+testContextSetup.landingPageProductName + " extracted from Home page");
	}
	
	@When("Added {string} items of the selected product to cart")
	public void Added_Items_Product(String quantity) {
		landingPage.incrementQuantity(Integer.parseInt(quantity));
		landingPage.addToCart();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}

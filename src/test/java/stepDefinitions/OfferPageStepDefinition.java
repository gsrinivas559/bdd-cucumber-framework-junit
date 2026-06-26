package stepDefinitions;

import org.junit.Assert;

import io.cucumber.java.en.Then;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.TestContextSetup;

public class OfferPageStepDefinition {

	public String offerPageProductName;
	TestContextSetup testContextSetup;
	OffersPage offersPage;
	LandingPage landingPage;
	
	//Single responsibility principle --> makes loosely coupled to reduce maintenance and applies to methods as well
	public OfferPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		this.offersPage = testContextSetup.pageObjectManager.getOffersPage();
		this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
	}
	
	@Then("^user searched with (.+) shortname in offers page$")
	public void user_searched_with_shortname_in_offers_page(String shortName) throws Exception {
		switchToOffersPage();
		offersPage.searchItem(shortName);
		Thread.sleep(2000);
		offerPageProductName = offersPage.getProductName();
		System.out.println("OfferPageProductName: "+offerPageProductName+" extracted from offers page");
	}
	
	public void switchToOffersPage() {
		landingPage.selectTopDealsPage();
		testContextSetup.genericUtils.switchToChildWindow();
	}
	
	@Then("validate product name in offers page matches with landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
		Assert.assertEquals(offerPageProductName, testContextSetup.landingPageProductName);
	}
}

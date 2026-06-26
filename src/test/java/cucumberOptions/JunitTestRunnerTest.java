package cucumberOptions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/features", glue="stepDefinitions", 
monochrome=true, tags="@OffersPage or @PlaceOrder", 
plugin= {"html:target/reports/cucumber.html", "json:target/reports/cucumber.json", 
		"pretty:target/reports/cucumber-html-pretty",
		"usage:target/reports/cucumber-usage",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
		"junit:target/reports/cucumber-results.xml",
		"rerun:target/failed_scenarios.txt",
		"pretty"})
public class JunitTestRunnerTest{
	

}

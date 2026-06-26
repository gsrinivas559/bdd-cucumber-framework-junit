package stepDefinitions;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContextSetup;

public class Hooks {

	TestContextSetup testContextSetup;
	WebDriver driver;
	
	public Hooks(TestContextSetup testContextSetup) throws Exception {
		this.testContextSetup = testContextSetup;
		driver = testContextSetup.testBase.webDriverManager();
	}
	
	@After
	public void AfterScenario() throws Exception {
		testContextSetup.testBase.webDriverManager().quit();
	}
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws Exception {
		if(scenario.isFailed()){
			File sourcePath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
			scenario.attach(fileContent, "image/png", scenario.getName());
		}
	}
	
}

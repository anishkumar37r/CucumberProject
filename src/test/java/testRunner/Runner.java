package testRunner;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		features = {"src/test/java/Features/login.feature"},
		dryRun = !true,
		snippets = SnippetType.CAMELCASE,
		monochrome = true,
		glue = {"steps", "Hooks"},
		
		plugin =  {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
		
//		plugin = {"pretty", "html:Cucumber", 
//				"json:reports/result.json",
//				"junit:reports/result.xml"},
		
		tags = {"@Smoke"}
		)

public class Runner extends AbstractTestNGCucumberTests {
	
	
	
	

}

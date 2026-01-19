/*package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		 features = "src/test/resources/Features",  // All .feature files here
	   //features = "src/test/resources/Features/Supervisor.feature",
		glue ={"stepDefinitions"},
		dryRun = false,
		monochrome =true, 
		plugin = {
				"pretty",
				"html:target/HtmlReports/loginReport.html",
				"json:target/cucumber.json",
				"junit:target/JunitReports/loginReport.xml",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		})

public class SupervisorRunner {

}
*/
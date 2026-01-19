/*
package testRunner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		//features = "src/test/resources/Features",  
		features = "src/test/resources/Features/WorkFlow.feature",
		glue ={"stepDefinitions"},
		tags = "~@ignore"
		dryRun = false,
		monochrome =true, 
		plugin = {
				"pretty",
				"html:target/HtmlReports/workReport.html",
				"json:target/cucumber.json",
				"junit:target/JunitReports/workReport.xml",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				
		})

public class WorkFlowRunner {

}
*/
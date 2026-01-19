package testRunner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
				 features = {
					        "src/test/resources/Features/DPGC.feature",
					        "src/test/resources/Features/HOD.feature",
					        "src/test/resources/Features/AcademicOffice.feature",
					        "src/test/resources/Features/SPGC.feature",
					        "src/test/resources/Features/Supervisor.feature",
					        "src/test/resources/Features/Student.feature",
					        "src/test/resources/Features/HooksDemo.feature",      
					        "src/test/resources/Features/OldArol.feature",
					        
					        //"src/test/resources/Features/WorkFlow.feature"  Exclude WorkFlow.feature here
					    },
		glue ={"stepDefinitions"},
		dryRun = false,
		monochrome =true, 
		plugin = {
				"pretty",
				"html:target/HtmlReports/loginReport.html",
				"json:target/cucumber.json",
				"junit:target/JunitReports/loginReport.xml",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				
		})

public class DPGCRunner {

}

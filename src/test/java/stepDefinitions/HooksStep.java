


package stepDefinitions;
 

import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HooksStep {
    public static WebDriver driver;  // Static

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        System.out.println("I am inside browser setup");
 }

@BeforeStep
public void user_inside_before_step()
{
	System.out.println("I am inside beforeStep==");

}

@AfterStep
public void user_outside_before_step()
{
	System.out.println("I am inside afterStep==");

}

@After(order = 1)
public void capture_scrrenshot_on_failure(Scenario scenario) {
	 if (scenario.isFailed()) {
         String fileName = scenario.getName().replaceAll("[^a-zA-Z0-9-_]", "_") 
        		    + "_" + System.currentTimeMillis();
         System.out.println("Failed scenario: " + scenario.getName());  // PRINT EACH FAILED ROW
         System.out.println("Saving screenshot: target/screenshots/" + fileName + ".png");
         try {
             File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
             new File("target/screenshots").mkdirs();
             FileUtils.copyFile(src, new File("target/screenshots/" + fileName + ".png"));
         } 
         catch (IOException e) 
         {
             System.out.println("Screenshot failed: " + e.getMessage());
         }
     }
}
/*
@After
public void user_inside_tear_down(Scenario scenario) throws IOException 
	
		{
			 System.out.println("I am inside teardown");
			
		}
		*/
	
//CHANGE THIS LINE (add order=0 and driver.quit())
@After(order = 0)
public void user_inside_tear_down(Scenario scenario) {
 System.out.println("I am inside teardown");
 if (driver != null) {
     driver.quit();  
 }
}


    
}






package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SupervisorStep {

WebDriver driver = HooksStep.driver;
@Given("User is on AROL login page")
public void user_is_on_arol_login_page() {

	
	driver.get("http://devacademic.iiti.ac.in/login");
}

@When("Supervisor enters credentials {string} and {string}")
public void supervisor_enters_credentials_and(String email, String password) {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys(email); //supervisor
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
}

@When("Supervisor clicks Sign me in button")
public void supervisor_clicks_sign_me_in_button() {
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize();
}

@When("Supervisor navigates to PSPC section")
public void supervisor_navigates_to_pspc_section() throws InterruptedException {
	Thread.sleep(1000);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	driver.findElement(By.xpath("//div[.='PSPC as Supervisor']")).click();
     
	
}

@When("Supervisor check Latest PSPC Report")
public void supervisor_check_latest_pspc_report() throws InterruptedException {
	Thread.sleep(2000);
	 driver.findElement(By.xpath("//div[.='Pending PSPC Report']")).click();
	  
}



@Then("Supervisor can access Recommended PSPC Report")
public void supervisor_can_access_recommended_pspc_report() throws InterruptedException {
	Thread.sleep(2000); 
	driver.findElement(By.xpath("//div[.='Recommended PSPC Report']")).click();
   
}

@Then("Supervisor logs out of the application successfully")
public void supervisor_logs_out_of_the_application_successfully() throws InterruptedException {
//  Click on Logout item
	        
	        Thread.sleep(2000);
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Hover/click to open dropdown first if needed
			WebElement userDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
				    By.cssSelector("div.navbar-item.navbar-user.dropdown")
				));
				userDropdown.click(); // or Actions to hover if it's a hover dropdown

				// Wait for logout link to be clickable with simpler, more reliable locator
				WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("//a[@href='http://devacademic.iiti.ac.in/logout']")
				));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutLink); // JS click bypasses overlay issues

				// Verify logout with flexible URL and invisibility wait
				wait.until(ExpectedConditions.or(
				    ExpectedConditions.urlContains("/login"),
				    ExpectedConditions.visibilityOfElementLocated(By.id("login-form")) // or login page element
				));
			//	System.out.println("Logout completed successfully");
				driver.quit();


}


}

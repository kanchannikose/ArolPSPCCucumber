package stepDefinitions;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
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

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AcademicOfficeStep {

	  WebDriver driver = HooksStep.driver;

@Given("the Academic Office user is on the login page")
public void the_academic_office_user_is_on_the_login_page() {
	
		
	driver.get("http://devacademic.iiti.ac.in/login");
	driver.manage().window().maximize();
}

@When("the user enters a valid emailid and password")
public void the_user_enters_a_valid_emailid_and_password() {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("doaa-office@iiti.ac.in");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
}

@When("click on Sign me in button")
public void click_on_sign_me_in_button() {
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
   
}

@Then("the Academic Office user should be redirected to the dashboard")
public void the_academic_office_user_should_be_redirected_to_the_dashboard() throws InterruptedException {
	driver.manage().window().maximize();
	Thread.sleep(2000);
}

@Then("click on PSPC and check PSPC status")
public void click_on_pspc_and_check_pspc_status() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	// Click main menu first
	

	WebElement pspc = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[normalize-space()='PSPC']")
	));
	pspc.click();

	// Scroll sidebar container
	WebElement container = driver.findElement(
	        By.xpath("//div[@class='ps__thumb-y']/ancestor::div[1]")
	);
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollTop += 400;", container);

  
}



@Then("logout successfully")
public void logout_successfully() throws InterruptedException, IOException {
//  Click on Logout item
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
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
			
			  
		    	driver.quit();
 

}



}

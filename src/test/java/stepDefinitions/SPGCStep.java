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

public class SPGCStep {
	
WebDriver driver = HooksStep.driver;
@Given("the SPGC user is on the login page")
public void the_spgc_user_is_on_the_login_page() {
	
	driver.get("http://devacademic.iiti.ac.in/login");
	
}

@When("the user enters a valid email and password")
public void the_user_enters_a_valid_email_and_password() {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("adoaa-pg@iiti.ac.in");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
}

@When("Click on Sign me in button")
public void clicks_on_the_Sign_me_in_button() {
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize();
	
}

@Then("the SPGC user should be redirected to the dashboard")
public void the_spgc_user_should_be_redirected_to_the_dashboard() throws InterruptedException {
   Thread.sleep(2000);
}
@Then("Click on PSPC and check PSPC status")
public void click_on_pspc_and_check_pspc_status() throws InterruptedException {

	WebElement container = driver.findElement(By.xpath("//div[@class='ps__thumb-y']/ancestor::div[contains(@class, 'ps')]"));
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollTop += 400;", container);
	driver.findElement(By.xpath("//div[normalize-space()='Approve PSPC']")).click();
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader") ));

	driver.findElement(By.xpath("//div[contains(text(),'Pending Report')]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[contains(text(),'PSPC Report')]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[contains(text(),'Approved Report')]")).click();
	Thread.sleep(2000);
	

}


@Then("Logout successfully")
public void logout_successfully() throws InterruptedException {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	//  Click on Logout item
	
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
		//System.out.println("Logout completed successfully");


}
}





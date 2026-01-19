package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HODStep {

WebDriver driver= HooksStep.driver;

@Given("HOD user is on AROL login page")
public void hod_user_is_on_arol_login_page() throws InterruptedException {
	
	
	driver.get("http://devacademic.iiti.ac.in/login");
	
	
}
@When("HOD enters credentials {string} and {string}")
public void hod_enters_credentials_email_and_password(String email, String password) {
    driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys(email);
    driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
   
}


@When("HOD clicks Sign me in button")
public void hod_clicks_sign_in_button() {  // No parameter
    driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
}

@When("dashboard window is maximized")
public void dashboard_window_is_maximized() throws InterruptedException {
  driver.manage().window().maximize();
  Thread.sleep(3000);
}

@When("HOD navigates to PSPC section")
public void hod_navigates_to_pspc_section() {
	
	
	driver.findElement(By.xpath("//div[normalize-space()='PSPC']")).click();
     
}

@When("HOD clicks Latest PSPC Report")
public void hod_clicks() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//pendingPspc report
	WebElement pendingPspc = wait.until(
		    ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[@class='menu-item has-sub expand']//div[@class='menu-submenu']")
		    )
	);
	pendingPspc.click();
}

@When("HOD waits for report to load")
public void hod_waits_for_report_to_load() throws InterruptedException {
	//pendingPspc report
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
	Thread.sleep(3000);
}

@Then("HOD can access Recommended PSPC Report")
public void hod_can_access() {

	//Recommended PSPC Report
			driver.findElement(By.xpath("//div[contains(text(),'Recommended PSPC Report')]")).click();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));


}


@Then("Logout of the application successfully")
public void logout_of_the_application_successfully() throws InterruptedException {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));

try {
// 1. Navigate to page where user is already logged in

// 3. Open user dropdown (top-right user icon + email)[file:70]
WebElement userDropdownToggle = wait.until(
        ExpectedConditions.elementToBeClickable(
                By.cssSelector("div.navbar-item.navbar-user.dropdown > a.navbar-link.dropdown-toggle")
        )
);
userDropdownToggle.click();

// 4. Wait for dropdown menu to be visible
WebElement dropdownMenu = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.navbar-item.navbar-user.dropdown div.dropdown-menu")
        )
);

// 5. Click on Logout item
WebElement logoutLink = wait.until(
        ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='navbar-item navbar-user dropdown']//div[contains(@class,'dropdown-menu')]//a[normalize-space()='Logout']")
        )
);
Thread.sleep(1000);
logoutLink.click();

// 6. Optional: verify that logout succeeded
//    Example: check that login page or some public element appears
//    (Update locator as per your actual login page)
wait.until(ExpectedConditions.urlContains("/login"));
System.out.println("Successfully login and logout completed");
} finally {
	//driver.quit(); 
}
}




}

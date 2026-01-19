package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class DPGCStep {

WebDriver driver = HooksStep.driver;
@Given("the DPGC user is on the login page")
public void the_user_is_on_the_login_page() throws InterruptedException {
	
	
	driver.get("http://devacademic.iiti.ac.in/login");
	driver.manage().window().maximize();

}

@When("the user enters a valid {string} and {string}")
public void the_user_enters_a_valid_username_and_password(String email, String password) {
   
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys(email);
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
}

@When("Click on Sign me in button of a page")
public void click_on_sign_me_in_button_of_a_page() {
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
}

@Then("the DPGC user should be redirected to the dashboard")
public void the_dpgc_user_should_be_redirected_to_the_dashboard() throws InterruptedException {
	Thread.sleep(3000);

	
}


@Then("Click on PSPC")
public void click_on_approve_pspc() throws InterruptedException {

	driver.findElement(By.xpath("//body/div[@id='app']/div[@id='content']/div[@id='sidebar']/div[contains(@class,'app-sidebar-content ps')]/div[contains(@class,'menu')]/div[5]/a[1]")).click();
	
	Thread.sleep(1000);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//Pending PSPC report
	WebElement latestPspc = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[.='Pending PSPC Report']")));
	latestPspc.click();
	
	
     
	Thread.sleep(2000);
	//Recommended PSPC Report
	driver.findElement(By.xpath("//div[contains(text(),'Recommended PSPC Report')]")).click();


	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));
}

@Then("Successful logout from user")
public void successful_logout_from_user() throws InterruptedException {
 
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

}

}

}

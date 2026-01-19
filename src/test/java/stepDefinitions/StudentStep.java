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

public class StudentStep {

WebDriver driver = HooksStep.driver;
@Given("Student  is on the login page")
public void student_is_on_the_login_page() {
	//WebDriverManager.chromedriver().setup();
//	driver=new ChromeDriver();
	
	
	driver.get("http://devacademic.iiti.ac.in/login");
	driver.manage().window().maximize();

}

@When("Student enters a valid {string} and {string}")
public void student_enters_a_valid_and(String email, String password) {

	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys(email);
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
}

@When("Student clicks on Sign me in button")
public void student_clicks_on_button() {
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();

}

@Then("It should be redirected to dashboard")
public void it_should_be_redirected_to_dashboard() throws InterruptedException {
	Thread.sleep(2000);
}

@Then("Verifies PSPC reports section is accessible")
public void verifies_pspc_reports_section_is_accessible() throws InterruptedException {
	driver.findElement(By.xpath("//a[@href='http://devacademic.iiti.ac.in/admin/pspc']//div[@class='menu-text']")).click();
    
	Thread.sleep(3000);
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));

}

@Then("Student performs successful logout")
public void student_performs_successful_logout() throws InterruptedException {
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

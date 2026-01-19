package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OldArolStep {
	WebDriver driver;
	@Given("User is on the login page")
	public void user_is_on_the_login_page() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("http://devacademic.iiti.ac.in:8084/academic/index.jsp");
		driver.manage().window().maximize();
	}

	@When("User enters Username and Password")
	public void user_enters_username_and_password() {
		driver.findElement(By.xpath("//input[@title='Username']")).sendKeys("amb");
		driver.findElement(By.xpath("//input[@title='Password']")).sendKeys("ROL@js#4371");
	}

	@When("Clicks on the login button")
	public void clicks_on_the_login_button() {
		driver.findElement(By.xpath("//input[@type='image']")).click();
	}

	@Then("User should be redirected to the dashboard")
	public void user_should_be_redirected_to_the_dashboard() throws InterruptedException {
		Thread.sleep(2000);
	}

	@Then("Click on other and select All PSPC status")
	public void click_on_other_and_select_all_pspc_status() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement otherMenu = wait.until(ExpectedConditions
		        .elementToBeClickable(By.xpath("//span[.='Other']/parent::a")));
		otherMenu.click();
	}

	@Then("Check Student list")
	public void check_student_list() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement secondItem = wait.until(ExpectedConditions
		        .elementToBeClickable(
		            By.xpath("//span[.='Other']/parent::a/following-sibling::ul/li[2]")
		        ));
		secondItem.click();
		
		//scroll
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	    Thread.sleep(2000);
		js.executeScript("window.scrollTo(0, 0);");

	}

	@Then("Logout successfully from old Arol")
	public void logout_successfully_from_old_arol() {
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));


	// 5. Click on Logout item
	
	               driver.findElement(By.xpath("//span[.='LogOut']")).click();
	       
	
	}



}

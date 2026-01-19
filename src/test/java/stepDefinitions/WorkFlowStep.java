package stepDefinitions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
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

public class WorkFlowStep {
	WebDriver driver = HooksStep.driver;
//Student Login -->
@Given("User is on AROL academic login page {string}")
public void user_is_on_arol_academic_login_page(String string) {
	
	driver.get("http://devacademic.iiti.ac.in/login");   
}


//1)************Check student id*******************
@When("Student logs in with credentials {string} and {string}")
public void student_logs_in_with_credentials_and(String string, String string2) {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("ph2501194003@iiti.ac.in");// JP Narayan National Center of Excellence in the Humanities Student
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize();
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

}

@When("Student navigates to {string} section")
public void student_navigates_to_section(String string) throws InterruptedException {
	driver.findElement(By.xpath("//a[@href='http://devacademic.iiti.ac.in/admin/pspc']//div[@class='menu-text']")).click();
    
	Thread.sleep(3000);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));
 driver.findElement(By.xpath("//a[normalize-space()='View']")).click();
 Thread.sleep(500);
 JavascriptExecutor js=(JavascriptExecutor) driver;
 js.executeScript("window.scrollBy(0, 500);");

 Thread.sleep(2000);
 
 
 driver.findElement(By.xpath("//a[normalize-space()='Close']")).click();
}

@When("Student logs out successfully")
public void student_logs_out_successfully() throws InterruptedException {
	try {
	    // 1. Navigate to page where user is already logged in
	   
	    // 3. Open user dropdown (top-right user icon + email)[file:70]
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
	    Thread.sleep(1000);
	  

	    // 5. Click on Logout item
	    WebElement logoutLink = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//div[@class='navbar-item navbar-user dropdown']//div[contains(@class,'dropdown-menu')]//a[normalize-space()='Logout']") ));
	    Thread.sleep(1000);
	    logoutLink.click();

	    // 6. Optional: verify that logout succeeded
	    //    Example: check that login page or some public element appears
	    //    (Update locator as per your actual login page)
	    wait.until(ExpectedConditions.urlContains("/login"));
	   System.out.println("Checked student id for PSPC Status!");
	   
	   
	}

	 finally {
	  
	}
}


//2)*************Check Supervisor id*******************
@When("Supervisor logs in with credentials {string} and {string}")
public void supervisor_logs_in_with_credentials_and(String string, String string2) throws InterruptedException {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("nmenon@iiti.ac.in"); //supervisor
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize();
	WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	Thread.sleep(1000);  
}

@When("Supervisor navigates to {string} then {string}")
public void supervisor_navigates_to_then(String string, String string2) throws InterruptedException {
	driver.findElement(By.xpath("//div[.='PSPC as Supervisor']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[.='Pending PSPC Report']")).click();
	Thread.sleep(2000); 


	
}
@When("Supervisor selects faculty panel:")
public void supervisor_selects_faculty_panel(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
                     
	
	driver.findElement(By.xpath("//button[normalize-space()='Accept']")).click();
	Thread.sleep(2000); 

	
	           //Select Faculty PSPC
	            WebElement Faculty1 = driver.findElement(By.xpath("//span[@id='select2-pspc_1-container']"));
	            Faculty1.click();
	            driver.findElement(By.xpath("//li[.='Dr. Devendra Deshmukh']")).click();
	            
	            WebElement Faculty2 = driver.findElement(By.xpath("//span[@id='select2-pspc_2-container']"));
	            Faculty2.click();
	            driver.findElement(By.xpath("//li[.='Dr. Sanjram Premjit Khanganba']")).click();
	           
	            
	            WebElement Faculty3 = driver.findElement(By.xpath("//span[@id='select2-pspc_3-container']"));
	            Faculty3.click();
	            driver.findElement(By.xpath("//li[.='Dr. Shaikh M Mobin']")).click();
	            
	            
	            WebElement Faculty4 = driver.findElement(By.xpath("//span[@id='select2-pspc_4-container']"));
	            Faculty4.click();
	            driver.findElement(By.xpath("//li[.='Dr. Neeraj Mishra']")).click();
	           
	            
	            WebElement Faculty5 = driver.findElement(By.xpath("//span[@id='select2-pspc_5-container']"));
	            Faculty5.click();
	            driver.findElement(By.xpath("//li[.='Dr. Raghunath Sahoo']")).click();
	            
	            
	             WebElement Faculty6 = driver.findElement(By.xpath("//span[@id='select2-pspc_6-container']"));
	            Faculty6.click();
	            driver.findElement(By.xpath("//li[.='Dr. Ankhi Roy']")).click();
	            Thread.sleep(3000);
	            
	                              
	            driver.findElement(By.xpath("//input[@value='Recommend']")).click();
	                             
	                         
	            Thread.sleep(1500);
                  
}

@When("Supervisor clicks {string} button")
public void supervisor_clicks_button(String string) {
	driver.findElement(By.xpath("//div[.='Recommended PSPC Report']")).click();
}

@When("Supervisor searches student in {string} using browser search")
public void supervisor_searches_student_in_using_browser_search(String string) throws InterruptedException, AWTException {

Thread.sleep(500);  // Wait for search box focus/appearance
Robot robot = new Robot();

//Open Ctrl+F search box
robot.keyPress(KeyEvent.VK_CONTROL);
robot.keyPress(KeyEvent.VK_F);
robot.keyRelease(KeyEvent.VK_F);
robot.keyRelease(KeyEvent.VK_CONTROL);
Thread.sleep(800);

//Clear existing text (Ctrl+A)
robot.keyPress(KeyEvent.VK_CONTROL);
robot.keyPress(KeyEvent.VK_A);
robot.keyRelease(KeyEvent.VK_A);
robot.keyRelease(KeyEvent.VK_CONTROL);
Thread.sleep(200);

//Type "SHRUTI HEMANT DESHMUKH" letter by letter
String target = "Shruti Hemant Deshmukh";
robot.setAutoDelay(75);
for (char c : target.toCharArray()) {
 robot.keyPress(Character.toUpperCase(c));
 robot.keyRelease(Character.toUpperCase(c));
}

Thread.sleep(1500);  // See yellow highlights in student tables

//Navigate matches (optional)
robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match
 Thread.sleep(500);
}

@When("Supervisor logs out successfully")
public void supervisor_logs_out_successfully() {
//  Click on Logout item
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
			System.out.println("Successfully navigated through PSPC section workflow of Supervisor!");



}


//********************3)Check DPGC id*******************
@When("DPGC logs in with credentials {string} and {string}")
public void dpgc_logs_in_with_credentials_and(String string, String string2) {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("cpgc-jpn@iiti.ac.in");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize(); 
}

@When("DPGC navigates to {string} then {string}")
public void dpgc_navigates_to_then(String string, String string2) throws InterruptedException, AWTException {
	Thread.sleep(2000);
	driver.findElement(By.xpath("//body/div[@id='app']/div[@id='content']/div[@id='sidebar']/div[contains(@class,'app-sidebar-content ps')]/div[contains(@class,'menu')]/div[5]/a[1]")).click();
	Thread.sleep(1000);
	//latest report

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement latestPspc = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[.='Pending PSPC Report']")));
	latestPspc.click();
	Thread.sleep(2000);                 
	                  
	                       /*                  
	
	//Open Ctrl+F search box
		Robot robot = new Robot();

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_F);
		robot.keyRelease(KeyEvent.VK_F);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(800);

		//Clear existing text (Ctrl+A)
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(200);

		//Type "Shruti Hemant Deshmukh" letter by letter
		String target = "Shruti Hemant Deshmukh";
		robot.setAutoDelay(75);
		for (char c : target.toCharArray()) {
		 robot.keyPress(Character.toUpperCase(c));
		 robot.keyRelease(Character.toUpperCase(c));
		}

		Thread.sleep(1500);  // See yellow highlights in student tables

		//Navigate matches (optional)
		robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match
                         */
	
	                 
	                      
		Thread.sleep(1500); 
	//Recommend button for PSPC Pending	
	//driver.findElement(By.xpath("//body[1]/div[3]/div[2]/div[4]/div[1]/div[2]/div[2]/div[1]/div[1]/table[1]/tbody[1]/tr[4]/td[6]/a[1]/button[1]")).click();
    
	driver.findElement(By.xpath("//button[@class='btn btn-primary btn-sm']")).click();
	Thread.sleep(3000);

	//view profile
	driver.findElement(By.xpath("//a[@class='btn btn-info me-1 mb-1 studentprofile']")).click();
	Thread.sleep(500);
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0, 500);");

	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[normalize-space()='Close']")).click();
                                      
}

@When("DPGC selects faculty panel:")
public void dpgc_selects_faculty_panel(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
	Thread.sleep(1000);
	
                       
	
	//PSPC 1
	 WebElement PSPC1 = driver.findElement(By.xpath("//span[@id='select2-pspc_1-container']"));
	 PSPC1.click();
	 
	 driver.findElement(By.xpath("//li[.='Dr. Ankhi Roy']")).click();
	 
	 //PSPC 2
	 WebElement PSPC2 = driver.findElement(By.xpath("//span[@id='select2-pspc_2-container']"));
	 PSPC2.click();
	 
	 driver.findElement(By.xpath("//li[.='Dr. Devendra Deshmukh']")).click();
	 
	 //PSPC 3
	 WebElement PSPC3 = driver.findElement(By.xpath("//span[@id='select2-pspc_3-container']"));
	 PSPC3.click();
	 
	 driver.findElement(By.xpath("//li[.='Dr. Neeraj Mishra']")).click();

	                          
	driver.findElement(By.xpath("//input[@value='Recommended']")).click();
	                      
	
	
	 
	Thread.sleep(1000);                   
	   
}

@When("DPGC clicks {string} button")
public void dpgc_clicks_button(String string) throws InterruptedException {

	//Recommended PSPC Report
	driver.findElement(By.xpath("//div[contains(text(),'Recommended PSPC Report')]")).click();
	Thread.sleep(1000);  // Wait for search box focus/appearance
  
}

@When("DPGC searches student in {string} using browser search")
public void dpgc_searches_student_in_using_browser_search(String string) throws InterruptedException, AWTException {

	//Open Ctrl+F search box
	Robot robot = new Robot();

	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_F);
	robot.keyRelease(KeyEvent.VK_F);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	Thread.sleep(800);

	//Clear existing text (Ctrl+A)
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_A);
	robot.keyRelease(KeyEvent.VK_A);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	Thread.sleep(200);

	//Type "Shruti Hemant Deshmukh" letter by letter
	String target = "Shruti Hemant Deshmukh";
	robot.setAutoDelay(75);
	for (char c : target.toCharArray()) {
	 robot.keyPress(Character.toUpperCase(c));
	 robot.keyRelease(Character.toUpperCase(c));
	}

	Thread.sleep(1500);  // See yellow highlights in student tables

	//Navigate matches (optional)
	robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match

	Thread.sleep(4000);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));


	


}

@When("DPGC logs out successfully")
public void dpgc_logs_out_successfully() throws InterruptedException {

Thread.sleep(500);


try {
    // 1. Navigate to page where user is already logged in
   
    // 3. Open user dropdown (top-right user icon + email)[file:70]
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
    WebElement logoutLink1 = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='navbar-item navbar-user dropdown']//div[contains(@class,'dropdown-menu')]//a[normalize-space()='Logout']")
            )
    );
    Thread.sleep(1000);
    logoutLink1.click();

    // 6. Optional: verify that logout succeeded
    //    Example: check that login page or some public element appears
    //    (Update locator as per your actual login page)
    wait.until(ExpectedConditions.urlContains("/login"));
   System.out.println("Successfully navigated through PSPC section workflow of DPGC!");
} finally {
    
}



}

//********************4) Check HOD id*********************


@When("HOD logs in with credentials {string} and {string}")
public void hod_logs_in_with_credentials_and(String string, String string2) throws InterruptedException {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("convenerjpn@iiti.ac.in");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize();
	Thread.sleep(2000);
}

@When("HOD navigates to {string} then {string}")
public void hod_navigates_to_then(String string, String string2) throws InterruptedException {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	driver.findElement(By.xpath("//div[normalize-space()='PSPC']")).click();
     
	
	//pendingPspc report
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	WebElement pendingPspc = wait.until(
	    ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[@class='menu-item has-sub expand']//div[@class='menu-submenu']")
	    )
	);
	pendingPspc.click();

	Thread.sleep(2000);
                         
	              
	//Recommend button
	driver.findElement(By.xpath("//button[normalize-space()='Recommend']")).click();
	Thread.sleep(2000); 
	                  
}

@When("HOD selects faculty panel:")
public void hod_selects_faculty_panel(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
                         
	                        
	//PSPC1
	WebElement Pspc1 = driver.findElement(By.xpath("//span[@id='select2-pspc_1-container']"));
	Pspc1.click();
	driver.findElement(By.xpath("//li[.='Dr. Devendra Deshmukh']")).click();


	//PSPC2
	WebElement Pspc2 = driver.findElement(By.xpath("//span[@id='select2-pspc_2-container']"));
	Pspc2.click();
	driver.findElement(By.xpath("//li[.='Dr. Ankhi Roy']")).click();

	//PSPC3
	WebElement Pspc3 = driver.findElement(By.xpath("//span[@id='select2-pspc_3-container']"));
	Pspc3.click();
	driver.findElement(By.xpath("//li[.='Dr. Neeraj Mishra']")).click();
 
	                        
Thread.sleep(2000); 
}

@When("HOD clicks {string} button")
public void hod_clicks_button(String string) throws InterruptedException {

	        
     driver.findElement(By.xpath("//input[@value='Recommended']")).click();
             

	Thread.sleep(2000);
//Recommended PSPC Report
driver.findElement(By.xpath("//div[contains(text(),'Recommended PSPC Report')]")).click();

}

@When("HOD searches student in {string} using browser search")
public void hod_searches_student_in_using_browser_search(String string) throws InterruptedException, AWTException {

Thread.sleep(500);  // Wait for search box focus/appearance
Robot robot = new Robot();

//Open Ctrl+F search box
robot.keyPress(KeyEvent.VK_CONTROL);
robot.keyPress(KeyEvent.VK_F);
robot.keyRelease(KeyEvent.VK_F);
robot.keyRelease(KeyEvent.VK_CONTROL);
Thread.sleep(800);

//Clear existing text (Ctrl+A)
robot.keyPress(KeyEvent.VK_CONTROL);
robot.keyPress(KeyEvent.VK_A);
robot.keyRelease(KeyEvent.VK_A);
robot.keyRelease(KeyEvent.VK_CONTROL);
Thread.sleep(200);

//Type "Shruti Hemant Deshmukh" letter by letter
String target = "Shruti Hemant Deshmukh";
robot.setAutoDelay(75);
for (char c : target.toCharArray()) {
 robot.keyPress(Character.toUpperCase(c));
 robot.keyRelease(Character.toUpperCase(c));
}

Thread.sleep(1500);  // See yellow highlights in student tables

//Navigate matches (optional)
robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match

Thread.sleep(4000);
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));
 
}

@When("HOD logs out successfully")
public void hod_logs_out_successfully() throws InterruptedException {

try {
    // 1. Navigate to page where user is already logged in
   
    // 3. Open user dropdown (top-right user icon + email)[file:70]
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
    WebElement logoutLink1 = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='navbar-item navbar-user dropdown']//div[contains(@class,'dropdown-menu')]//a[normalize-space()='Logout']")
            )
    );
    Thread.sleep(1000);
    logoutLink1.click();

    // 6. Optional: verify that logout succeeded
    //    Example: check that login page or some public element appears
    //    (Update locator as per your actual login page)
    wait.until(ExpectedConditions.urlContains("/login"));
   System.out.println("Successfully navigated through PSPC section workflow of HOD!");
} finally {
    
}



}


//****************5) Check Academic Office id**************
@When("Academic Office logs in with credentials {string} and {string}")
public void academic_office_logs_in_with_credentials_and(String string, String string2) throws InterruptedException {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("doaa-office@iiti.ac.in");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize();


	Thread.sleep(2000);
}

@When("Academic Office navigates to {string} then {string}")
public void academic_office_navigates_to_then(String string, String string2) throws InterruptedException {
	Thread.sleep(2000);

	// Click main menu first
	WebDriverWait wait3 =  new WebDriverWait (driver, Duration.ofSeconds(20));
	WebElement pspc = wait3.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[normalize-space()='PSPC']")
	));
	pspc.click();
	Thread.sleep(2000);

 
}

@When("Academic Office selects faculty panel:")
public void academic_office_selects_faculty_panel(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
	
	              
	
	driver.findElement(By.xpath("//tbody/tr[1]/td[7]/a[1]/button[1]")).click();

	//view profile
	driver.findElement(By.xpath("//a[normalize-space()='View Profile']")).click();
	Thread.sleep(500);
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0, 500);");

	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[normalize-space()='Close']")).click();

	//PSPC1
	WebElement P_spc1 = driver.findElement(By.xpath("//span[@id='select2-pspc_1-container']"));
	P_spc1.click();
	driver.findElement(By.xpath("//li[.='Dr. Raghunath Sahoo']")).click();

	//PSPC2
	WebElement P_spc2 = driver.findElement(By.xpath("//span[@id='select2-pspc_2-container']"));
	P_spc2.click();
	driver.findElement(By.xpath("//li[.='Dr. Sanjram Premjit Khanganba']")).click();

	//PSPC3
	WebElement P_spc3 = driver.findElement(By.xpath("//span[@id='select2-pspc_3-container']"));
	P_spc3.click();
	driver.findElement(By.xpath("//li[.='Select Faculty']")).click();


	Thread.sleep(1000);
	
	
}

@When("Academic Office clicks {string} radio button")
public void academic_office_clicks_radio_button(String string) throws InterruptedException {
                     
	                    
	
	// Recommended radio button
    driver.findElement(By.xpath("//input[@value='Recommended']")).click();
    Thread.sleep(1000);
                     
}

@When("Academic Office searches student in PSPC reports using browser find")
public void academic_office_searches_student_in_pspc_reports_using_browser_find() throws InterruptedException, AWTException {

    // ✅ Step 2: Wait for presence, then JS click (bypasses all issues)
	WebDriverWait wait =  new WebDriverWait (driver, Duration.ofSeconds(20));
       WebElement PSPCReport = wait.until(ExpectedConditions.presenceOfElementLocated(
           By.xpath("//div[normalize-space()='PSPC']/parent::a/following-sibling::div[2]//a[1]")));
      JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("arguments[0].click();", PSPCReport);
       
      
    Thread.sleep(500);  // Wait for search box focus/appearance
    //Robot robot = new Robot();

    //Open Ctrl+F search box
    Robot robot = new Robot();
    robot.keyPress(KeyEvent.VK_CONTROL);
    robot.keyPress(KeyEvent.VK_F);
    robot.keyRelease(KeyEvent.VK_F);
    robot.keyRelease(KeyEvent.VK_CONTROL);
    Thread.sleep(800);

    //Clear existing text (Ctrl+A)
    robot.keyPress(KeyEvent.VK_CONTROL);
    robot.keyPress(KeyEvent.VK_A);
    robot.keyRelease(KeyEvent.VK_A);
    robot.keyRelease(KeyEvent.VK_CONTROL);
    Thread.sleep(200);

    //Type "Shruti Hemant Deshmukh" letter by letter
    String target = "Shruti Hemant Deshmukh";
    robot.setAutoDelay(75);
    for (char c : target.toCharArray()) {
     robot.keyPress(Character.toUpperCase(c));
     robot.keyRelease(Character.toUpperCase(c));
    }

    Thread.sleep(1500);  // See yellow highlights in student tables

    //Navigate matches (optional)
    robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match
    Thread.sleep(2000);


   
}

@When("Academic Office navigates to {string} section")
public void academic_office_navigates_to_section(String string) {
	 //Scroll + direct JS click bypasses clickable check
	//verified report
    WebElement VerifiedReport = driver.findElement(By.xpath("//div[.='Verified Report']"));
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", VerifiedReport);

}


@Then("Academic Office logs out successfully")
public void academic_office_logs_out_successfully() throws InterruptedException {

try {
    // 1. Navigate to page where user is already logged in
   
    // 3. Open user dropdown (top-right user icon + email)[file:70]
	WebDriverWait wait =  new WebDriverWait (driver, Duration.ofSeconds(20));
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
    WebElement logoutLink1 = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='navbar-item navbar-user dropdown']//div[contains(@class,'dropdown-menu')]//a[normalize-space()='Logout']")
            )
    );
    Thread.sleep(1000);
    logoutLink1.click();

    // 6. Optional: verify that logout succeeded
    //    Example: check that login page or some public element appears
    //    (Update locator as per your actual login page)
    wait.until(ExpectedConditions.urlContains("/login"));
   System.out.println("Successfully navigated through PSPC section workflow of Academic Office!");
} finally {
    
}

}

//***********6) Check SPGC id***************
@When("SPGC logs in with credentials {string} and {string}")
public void spgc_logs_in_with_credentials_and(String string, String string2) throws InterruptedException {
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("adoaa-pg@iiti.ac.in");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("iiti@1234");
	driver.findElement(By.xpath("//button[normalize-space()='Sign me in']")).click();
	driver.manage().window().maximize();
	Thread.sleep(2000);
}

@When("SPGC navigates to {string} then {string}")
public void spgc_navigates_to_then(String string, String string2) throws InterruptedException {

	WebElement container = driver.findElement(By.xpath("//div[@class='ps__thumb-y']/ancestor::div[contains(@class, 'ps')]"));
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	//Approve PSPC
	js.executeScript("arguments[0].scrollTop += 400;", container);
	driver.findElement(By.xpath("//div[normalize-space()='Approve PSPC']")).click();

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader") ));
	
	//Pending Report
	driver.findElement(By.xpath("//div[contains(text(),'Pending Report')]")).click();

	Thread.sleep(2000);

}

@When("SPGC selects faculty panel:")
public void spgc_selects_faculty_panel(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
	              

	driver.findElement(By.xpath("//tbody/tr[1]/td[7]/a[1]/button[1]")).click();

	//view profile
	driver.findElement(By.xpath("//a[normalize-space()='View Profile']")).click();
	Thread.sleep(500);
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0, 500);");

	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[normalize-space()='Close']")).click();
	
	//PSPC1
	WebElement P_spc1 = driver.findElement(By.xpath("//span[@id='select2-pspc_1-container']"));
	P_spc1.click();
	driver.findElement(By.xpath("//li[.='Dr. Raghunath Sahoo']")).click();

	//PSPC2
	WebElement P_spc2 = driver.findElement(By.xpath("//span[@id='select2-pspc_2-container']"));
	P_spc2.click();
	driver.findElement(By.xpath("//li[.='Dr. Sanjram Premjit Khanganba']")).click();

	//PSPC3
	WebElement P_spc3 = driver.findElement(By.xpath("//span[@id='select2-pspc_3-container']"));
	P_spc3.click();
	driver.findElement(By.xpath("//li[.='Select Faculty']")).click();
	Thread.sleep(1000);
	                       
	driver.findElement(By.xpath("//input[@value='Recommended']")).click();
	Thread.sleep(2000);
	//System.out.println(driver.getTitle());
                           
	        
}

@When("SPGC navigates to {string}")
public void spgc_navigates_to(String string) throws InterruptedException, AWTException {
	
	//3)PSPC Report
	driver.findElement(By.xpath("//div[contains(text(),'PSPC Report')]")).click();
	Thread.sleep(2000);
	  // Wait for search box focus/appearance


	//Open Ctrl+F search box
	Robot robot = new Robot();
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_F);
	robot.keyRelease(KeyEvent.VK_F);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	Thread.sleep(800);

	//Clear existing text (Ctrl+A)
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_A);
	robot.keyRelease(KeyEvent.VK_A);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	Thread.sleep(200);

	//Type "Shruti Hemant Deshmukh" letter by letter
	String target = "Shruti Hemant Deshmukh";
	robot.setAutoDelay(75);
	for (char c : target.toCharArray()) {
	 robot.keyPress(Character.toUpperCase(c));
	 robot.keyRelease(Character.toUpperCase(c));
	}

	Thread.sleep(1500);  // See yellow highlights in student tables

	//Navigate matches (optional)
	robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match
	Thread.sleep(2000);
	
	//4)Approved Report
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));
	driver.findElement(By.xpath("//div[contains(text(),'Approved Report')]")).click();

	//Open Ctrl+F search box
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_F);
	robot.keyRelease(KeyEvent.VK_F);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	Thread.sleep(800);

	//Clear existing text (Ctrl+A)
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_A);
	robot.keyRelease(KeyEvent.VK_A);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	Thread.sleep(200);

	//Type "Ayushi Tiwari" letter by letter

	robot.setAutoDelay(75);
	for (char c : target.toCharArray()) {
	robot.keyPress(Character.toUpperCase(c));
	robot.keyRelease(Character.toUpperCase(c));
	}
	
	Thread.sleep(1500);  // See yellow highlights in student tables

	//Navigate matches (optional)
	robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match
	Thread.sleep(2000);

	
	

}

@When("SPGC logs out successfully")
public void spgc_logs_out_successfully() throws InterruptedException {
	try {
	    // 1. Navigate to page where user is already logged in
	   
	    // 3. Open user dropdown (top-right user icon + email)[file:70]
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
	    WebElement logoutLink1 = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//div[@class='navbar-item navbar-user dropdown']//div[contains(@class,'dropdown-menu')]//a[normalize-space()='Logout']")
	            )
	    );
	    Thread.sleep(1000);
	    logoutLink1.click();

	    // 6. Optional: verify that logout succeeded
	    //    Example: check that login page or some public element appears
	    //    (Update locator as per your actual login page)
	    wait.until(ExpectedConditions.urlContains("/login"));
	   System.out.println("Successfully navigated through PSPC section workflow of SPGC!");
	} finally {
	    
	}

		

}



//***********7) Check Student list of old Arol***************
@Given("User is on old AROL page {string}")
public void user_is_on_old_arol_page(String string) {
	 driver.get("http://devacademic.iiti.ac.in:8084/academic/index.jsp");
}

@When("user login with credentials {string} and {string}")
public void user_login_with_credentials_and(String string, String string2) throws InterruptedException {
	driver.findElement(By.xpath("//input[@title='Username']")).sendKeys("amb");
	driver.findElement(By.xpath("//input[@title='Password']")).sendKeys("ROL@js#4371");
	driver.findElement(By.xpath("//input[@type='image']")).click();
	driver.manage().window().maximize();
	Thread.sleep(1000);

	
}





@When("User navigates to {string} menu second item")
public void user_navigates_to_menu_second_item(String string) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement otherMenu = wait.until(ExpectedConditions
	        .elementToBeClickable(By.xpath("//span[.='Other']/parent::a")));
	otherMenu.click();

	WebElement secondItem = wait.until(ExpectedConditions
	        .elementToBeClickable(
	            By.xpath("//span[.='Other']/parent::a/following-sibling::ul/li[2]")
	        ));
	secondItem.click();
}

@When("User searches student in student list using browser search")
public void user_searches_student_in_student_list_using_browser_search() throws InterruptedException, AWTException {
	   Thread.sleep(4000);
	   
	    Thread.sleep(500);  // Wait for search box focus/appearance


	    //Open Ctrl+F search box
	    Robot robot = new Robot();
	    robot.keyPress(KeyEvent.VK_CONTROL);
	    robot.keyPress(KeyEvent.VK_F);
	    robot.keyRelease(KeyEvent.VK_F);
	    robot.keyRelease(KeyEvent.VK_CONTROL);
	    Thread.sleep(800);

	    //Clear existing text (Ctrl+A)
	    robot.keyPress(KeyEvent.VK_CONTROL);
	    robot.keyPress(KeyEvent.VK_A);
	    robot.keyRelease(KeyEvent.VK_A);
	    robot.keyRelease(KeyEvent.VK_CONTROL);
	    Thread.sleep(200);

	    //Type "Shruti Hemant Deshmukh" letter by letter
	    String target = "Shruti Hemant Deshmukh";
	    robot.setAutoDelay(75);
	    for (char c : target.toCharArray()) {
	     robot.keyPress(Character.toUpperCase(c));
	     robot.keyRelease(Character.toUpperCase(c));
	    }

	    Thread.sleep(1500);  // See yellow highlights in student tables

	    //Navigate matches (optional)
	    robot.keyPress(KeyEvent.VK_ENTER);  // Jump to first match
	    Thread.sleep(2000);


	   
		
}

@When("User logs out")
public void user_logs_out() throws InterruptedException {
	Thread.sleep(1000);

	  driver.findElement(By.xpath("//span[.='LogOut']")).click();
  	System.out.println("Successfully navigated student list of old Arol!");
		
}




}

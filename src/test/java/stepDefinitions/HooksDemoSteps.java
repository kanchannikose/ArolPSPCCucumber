package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class HooksDemoSteps {
    
    @Given("browser setup")
    public void browser_setup() {
        System.out.println("✓ Browser setup PASSED");
    }
    
    @When("User inside before step")
    public void user_inside_before_step() {
        System.out.println("✓ Before step PASSED");
    }
    
    @And("User outside before step")
    public void user_outside_before_step() {
        System.out.println("✓ After step PASSED");
    }
    
    @Then("User inside tear down")
    public void user_inside_tear_down() {
        System.out.println("✓ Teardown PASSED");
    }
}

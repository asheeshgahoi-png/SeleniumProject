package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps {

    @Given("User is on login page")
    public void user_is_on_login_page() {
        System.out.println("User is on Login Page");
    }

    @When("User enters valid username and password")
    public void user_enters_valid_username_and_password() {
        System.out.println("User enters valid credentials");
    }

    @Then("User should be navigated to the home page")
    public void user_should_be_navigated_to_the_home_page() {
        System.out.println("User navigated to Home Page");
    }
}

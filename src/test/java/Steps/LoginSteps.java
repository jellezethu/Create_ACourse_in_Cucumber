package Steps;

import Pages.HomePage;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginSteps extends Base {

    @Given("the user is on the home page")
    public void the_user_is_on_the_home_page() {


    }

    @And("the user navigates to the login page")
    public void the_user_navigates_to_the_login_page() {
        homePage.clickLoginButton();
    }

    @And("the user enters valid username(.*)$")
    public void the_user_enters_valid_username(String username) {
    }

   @And("the user enters a valid password (.*)$")
    public void the_user_enters_valid_password(String password) {
    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
    }

    @Then("the user should be redirected to the dashboard")
    public void the_user_should_be_redirected_to_the_dashboard() {
    }


}
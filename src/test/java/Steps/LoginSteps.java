package Steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginSteps {

    WebDriver driver;

    @Given("the user is on the home page")
    public void the_user_is_on_the_home_page() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        Thread.sleep(5000);

    }

    @And("the user navigates to the login page")
    public void the_user_navigates_to_the_login_page() {
        driver.findElement(By.xpath("//span[text()='Login']\n")).click();

    }

    @And("the user enters valid username(.*)$")
    public void the_user_enters_valid_username(String username) {
        driver.findElement(By.id("login-email")).sendKeys(username);

    }

   @And("the user enters a valid password (.*)$")
    public void the_user_enters_valid_password(String password) {
        driver.findElement(By.id("login-password")).sendKeys(password);

    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
        driver.findElement(By.id("login-submit")).click();
    }

    @Then("the user should be redirected to the dashboard")
    public void the_user_should_be_redirected_to_the_dashboard() {
        driver.findElement(By.xpath("//span[@class='welcome-word' and text()='Welcome']\n")).isDisplayed();

    }


}
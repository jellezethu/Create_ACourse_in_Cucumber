package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement loginButton;

    public HomePage() {
        this.driver = driver;
    }
    public void clickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(driver -> loginButton.isDisplayed());
        loginButton.isDisplayed();
        loginButton.click();
    }

}

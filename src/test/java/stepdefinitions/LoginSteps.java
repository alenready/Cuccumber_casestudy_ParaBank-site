package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Utils.DriverManager;
import java.time.Duration;

public class LoginSteps {

    private WebDriver driver = DriverManager.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @When("user enters {string} and {string}")
    public void user_enters_and(String Username, String Password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
                .clear();
        driver.findElement(By.name("username")).sendKeys(Username);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")))
                .clear();
        driver.findElement(By.name("password")).sendKeys(Password);
    }

    @When("click login buttion")
    public void click_login_buttion() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Log In']")))
                .click();
    }

    @Then("login should be success")
    public void login_should_be_success() {

        boolean status = wait.until(ExpectedConditions
                .textToBePresentInElementLocated(By.tagName("body"), "Accounts Overview"));

        if (!status) {
            throw new AssertionError("Login FAILED!");
        }

        System.out.println(" Login SUCCESS ");
    }
}

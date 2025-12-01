package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import Utils.DriverManager;
import java.time.Duration;

public class SavingAccSteps {

	
		    private WebDriver driver = DriverManager.getDriver();
	    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    @Given("user is logged in to ParaBank")
	    public void user_is_logged_in_to_para_bank() {
	        wait.until(ExpectedConditions.urlContains("overview.htm"));
	    }

	    @When("user clicks on Open New Account link")
	    public void user_clicks_on_open_new_account_link() {
	        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Open New Account"))).click();
	    }

	    @When("user selects Savings account type")
	    public void user_selects_savings_account_type() {
	        Select accountType = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("type"))));
	        accountType.selectByVisibleText("SAVINGS");
	    }

	    @When("user submits the new account request")
	    public void user_submits_the_new_account_request() {
	        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='submit']"))).click();
	    }

	    @Then("a new Savings account should be created successfully")
	    public void a_new_savings_account_should_be_created_successfully() {

	        boolean status = wait.until(
	                ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "Account Opened!")
	        );

	        if (!status) {
	            throw new AssertionError("Savings Account Creation Failed!");
	        }

	        System.out.println("New Savings Account Successfully Created ");
	    }
	}

	
	


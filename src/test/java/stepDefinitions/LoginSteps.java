package stepDefinitions;

import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LoginPage;
import utilities.BaseClass;

public class LoginSteps extends BaseClass {
	LoginPage loginPage;
	
	@Given("User is on the login page")
	public void user_is_on_the_login_page() {
		//initializeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		loginPage = new LoginPage(driver);
		loginPage.checkLoginPageLoaded();
	}
	
	@When("^User (?:enters|types \"([^\" as (?:username|Username) and \"([^\"]*)\" as (?:password|Password$")
	public void user_enters_username_and_password(String username, String password) {
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
	}
	@When("User clicked on Submit Button")
	public void user_clicked_on_submit_button() {
		loginPage.clickSubmit();
	}
	@Then("User is landed to the homepage")
	public void user_is_landed_to_the_homepage() {
		boolean isHomePage = driver.getCurrentUrl().contains("logged-in-successfully");
		Assert.assertTrue(isHomePage);
		quitDriver();
	}
	
}

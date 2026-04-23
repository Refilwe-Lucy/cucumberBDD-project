package stepDefinitions;

//import java.sql.DriverManager;

import org.junit.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pageObjects.HomePage;
import utilities.BaseClass;

public class HomePageSteps extends BaseClass {
    HomePage homePage;
    
	@Then("User should be landed on homepage")
	public void user_should_be_landed_on_the_homepage() {
		homePage = new HomePage(driver);
		homePage.verifyHomePage();
		System.out.println("User is on the homepage.");
	}
	@When("User logs out from the application")
	public void user_logs_out_from_the_application() {
		homePage.clickLogout();
		System.out.println("User logged out successfully.");
	}
	
	@When("User seaches for {string} on homepage")
	public void user_searches_for_product_on_homepage(String searchText) {
		homePage.enterSearchText(searchText);
		homePage.clickSearchButton();
		System.out.println("User searched for: " +searchText);
	}
   @Then("User sees welcome message as {string}")
   public void user_sees_welcome_message_as(String expectedMessage) {
	   String actualMessage = homePage.getWelcomeMessage();
	   Assert.assertEquals(expectedMessage,  actualMessage);
	   System.out.println("Welcome message validated:" +actualMessage);
   }
}

package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.ProfilePage;
import utilities.BaseClass;

public class ProfileSteps extends BaseClass {
	ProfilePage profilepage = new ProfilePage(driver);
	@When("^User updates profile name to \"([^\"]*)\"$")
	public void user_updates_profile_name_to(String name) {
		profilepage.enterProfileName(name);
		profilepage.clickSave();
	}
	@Then("^Profile should be updated successfully$")
	public void profile_should_be_updated_successfully() {
		profilepage.verifyProfileUpdated();
	}

}

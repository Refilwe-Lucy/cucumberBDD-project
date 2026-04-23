package pageObjects;

//import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProfilePage {
	WebDriver driver;
	
	public ProfilePage(WebDriver driver) {
		  this.driver = driver;
		  PageFactory.initElements(driver, this);
	  }
	  
	  @FindBy(id = "profileName")
	  WebElement profileNameInput;
	  
	  @FindBy(id = "saveProfile")
	  WebElement saveButton;
	  
	  @FindBy(xpath = "//div[contains(text(), 'Profile updated successfully')]")
	  WebElement successMessage;
	  
	  
	  public void enterProfileName(String name) {
		 profileNameInput.clear();
		 profileNameInput.sendKeys(name);
	  }
	  
	  public void clickSave() {
		  saveButton.click();
	  }
	  
	  public void verifyProfileUpdated() {
		  Assert.assertTrue(successMessage.isDisplayed());
	  }

}

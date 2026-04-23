package pageObjects;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	  
	  public HomePage(WebDriver driver) {
		  this.driver = driver;
		  PageFactory.initElements(driver, this);
	  }
	  
	  @FindBy(xpath = "//h1[contains(text(), 'Loggedin successfully')]")
	  private WebElement successMessage;
	  
	  @FindBy(id = "welcomeMessage")
	  private WebElement welcomeMessage;
	  
	  @FindBy(id = "logoutButton")
	  private WebElement logoutButton;
	  
	  @FindBy(id = "searchInput")
	  private WebElement searchInput;
	  
	  @FindBy(id = "searchButton")
	  private WebElement searchButton;
	  
	  
	  
	  public void verifyHomePage() {
		  Assert.assertTrue(successMessage.isDisplayed());
	  }
  
	  public String getWelcomeMessage() {
		  return welcomeMessage.getText();
	  }
	  
	  public void enterSearchText(String searchText) {
		  searchInput.clear();
		  searchInput.sendKeys(searchText);
	  }
	  
	  public void clickSearchButton() {
		  searchButton.click();
	  }
	  public void clickLogout() {
		  logoutButton.click();
	  }
}

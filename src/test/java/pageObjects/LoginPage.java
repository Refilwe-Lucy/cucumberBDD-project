package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
  WebDriver driver;
  
  public LoginPage(WebDriver driver) {
	  this.driver = driver;
	  PageFactory.initElements(driver, this);
  }
  
  /*@FindBy(xpath = "//h2[text()='Test login']")
  WebElement loginTitle;
  */
  
  @FindBy(id = "username")
  WebElement usernameInput;
  
  @FindBy(id = "password")
  WebElement passwordInput;
  
  @FindBy(id = "submit")
  WebElement submitButton;
  
  
  public void checkLoginPageLoaded() {
	  usernameInput.isDisplayed();
	  //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  //wait.until(ExpectedConditions.visibilityOf(loginTitle));
  }
  public void enterUsername(String username) {
	  usernameInput.clear();
	  usernameInput.sendKeys(username);
  }
  public void enterPassword(String password) {
	  passwordInput.clear();
	  passwordInput.sendKeys(password);
  }
  
  public void clickSubmit() {
	  submitButton.click();
  }
}

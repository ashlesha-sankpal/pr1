package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	@FindBy(id = "ap_email_login")
	private WebElement emailId;

	@FindBy(id = "ap_email_login")
	private WebElement header;

	@FindBy(css = "input[type='submit']")
	private WebElement continueBtn;

	@FindBy(id = "ap_password")
	private WebElement password;

	// Note: The XPath in the image appears to select the second alert content element
	@FindBy(xpath = "(//div[@class='a-alert-content'])[1]")
	private WebElement errorMesage; // Note: Typo 'Mesage' preserved from the image

	private WebDriverWait wait;

	// To verify each page
	public void verifyLoginPage() {
		boolean result = header.isDisplayed();
		if (result) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

	// To verify content expected results
	public void verifyWrongEmailErrorTest() {
		// Method body is empty in the screenshot
	}
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofMillis(6000));
	}

	// Sends the email (username) to the email ID field
	public void sendUsername(String email) {
		wait.until(ExpectedConditions.visibilityOf(this.emailId));
		this.emailId.sendKeys(email);
	}

	// Sends the password to the password field
	public void sendPassword(String pass) {
		wait.until(ExpectedConditions.visibilityOf(this.password));
		this.password.sendKeys(pass);
	}

	// Clicks the continue button
	public void clickOnContinueButton() {
		wait.until(ExpectedConditions.visibilityOf(this.continueBtn)).click();
	}

	// Returns the text of the error message element
	public String getErrorMesage() {
		return this.errorMesage.getText();
	}
}

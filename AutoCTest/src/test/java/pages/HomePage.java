package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	@FindBy (id="twotabsearchtextbox")
	private WebElement searchBar;

	@FindBy (id="nav-search-submit-button")
	private WebElement searchBtn;

	@FindBy (css="#nav-link-accountlist .nav-line-2")
	private WebElement accountList;

	@FindBy (className="nav-action-inner")
	private WebElement signIn;

	@FindBy (id="nav-cart")
	private WebElement cartBucket;

	@FindBy (xpath="//div[@class='navFooterlinkCol navAccessibility']/a)[2]")
	private WebElement careers;

	@FindBy (xpath="//div[@class='navFooterlinkCol navAccessibility']/a)[4]")
	private WebElement amazonServices;


	private WebDriver driver;
	private Wait <WebDriver> wait;

	// driver_1 = driver = new ChromeDriver
	public HomePage(WebDriver driver) {

		// to find the all WebElement of "this" class
		PageFactory.initElements(driver, this);

		// driver_3 = driver_1 = new ChromeDriver();
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofMillis(60000));
	}

	public void enterSearchData(String key) {
		wait.until(ExpectedConditions.visibilityOf(this.searchBar));
		this.searchBar.sendKeys(key);
	}

	public void clickOnSearchButton() {
		wait.until(ExpectedConditions.elementToBeClickable(this.searchBtn));
		this.searchBtn.click();
	}

	public void clickOnAccountList() {
		try {
		wait.until(ExpectedConditions.elementToBeClickable(this.accountList));
		this.accountList.click();
		}
		catch(Exception e)
		{
			System.err.println("failed to click on account");
			e.printStackTrace();
		}
	}

	public void clickOnSignInButton() {
		wait.until(ExpectedConditions.visibilityOf(this.accountList));
		Actions actions = new Actions(this.driver);
		actions.moveToElement(this.accountList).moveToElement(this.signIn).click().build().perform();;
	}

	public void clickOnCartBucket() {
		wait.until(ExpectedConditions.elementToBeClickable(this.cartBucket));
		this.cartBucket.click();
	}

	public void clickOnCareers() {
		// TODO Auto-generated method stub
		wait.until(ExpectedConditions.elementToBeClickable(this.cartBucket));
		this.careers.click();
	}
		
		public void amazonServices() {
			// TODO Auto-generated method stub
			wait.until(ExpectedConditions.elementToBeClickable(this.amazonServices));
			this.amazonServices.click();
		
	}
}
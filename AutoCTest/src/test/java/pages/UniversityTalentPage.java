package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class UniversityTalentPage {

    @FindBy(xpath = "(//fieldset[contains(@class, 'filter-module_root')])[1]//ul/li/span/div")
    private List<WebElement> countryCheckBox;

    @FindBy(xpath = "(//fieldset[contains(@class, 'filter-module_root')])[1]//ul/li//span/div/span")
    private List<WebElement> countryWiseOpenPosition;

    @FindBy(xpath = "(//fieldset[contains(@class, 'filter-module_root')])[2]//ul/li/span/div")
    private List<WebElement> stateCheckBox;

    @FindBy(xpath = "(//fieldset[contains(@class, 'filter-module_root')])[2]//ul/li//span/div/span")
    private List<WebElement> stateWiseOpenPosition;

    @FindBy(xpath = "(//fieldset[contains(@class, 'filter-module_root')])[3]//ul/li/span/div")
    private List<WebElement> cityCheckBox;

    @FindBy(xpath = "(//fieldset[contains(@class, 'filter-module_root')])[3]//ul/li//span/div/span")
    private List<WebElement> cityWiseOpenPosition;

    
    @FindBy(xpath = "//ul[contains(@class, 'jobs-module_root_8Y8Hp')]//div[2][@data-test-component='StencilText']")
    private List<WebElement> searchResults;

    private WebDriverWait wait;

    public UniversityTalentPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofMillis(60000));
    }

    public String selectCountry(String country) {
        wait.until(ExpectedConditions.elementToBeClickable(this.countryCheckBox.get(0)));
        for (int i = 0; i < this.countryCheckBox.size(); i++) {
            String text = this.countryCheckBox.get(i).getText();
            System.out.println(text);
            if (this.countryCheckBox.get(i).getText().equalsIgnoreCase(country)) {
                this.countryCheckBox.get(i).click();
                String countryCount = this.countryWiseOpenPosition.get(i).getText();
                return countryCount;
            }
        }
        return null;
    }

    public String selectState(String country) {
        wait.until(ExpectedConditions.elementToBeClickable(this.stateCheckBox.get(0)));
        for (int i = 0; i < this.stateCheckBox.size(); i++) {
            if (this.stateCheckBox.get(i).getText().equalsIgnoreCase(country)) {
                this.stateCheckBox.get(i).click();
                String countryCount = this.stateWiseOpenPosition.get(i).getText();
                return countryCount;
            }
        }
        return null;
    }

    public String selectCity(String country) {
        wait.until(ExpectedConditions.elementToBeClickable(this.cityCheckBox.get(0)));
        for (int i = 0; i < this.cityCheckBox.size(); i++) {
            if (this.cityCheckBox.get(i).getText().equalsIgnoreCase(country)) {
                this.cityCheckBox.get(i).click();
                String countryCount = this.cityWiseOpenPosition.get(i).getText();
                return countryCount;
            }
        }
        return null;
    }

    public void verifySearchResult(String countryCode) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(this.searchResults.get(0)));
            for (int i = 0; i < this.searchResults.size(); i = i + 2) {
                String text = this.searchResults.get(i).getText(); // e.g. Washington DC XXX

                // Verification
                String actualCountryCode = text.trim().substring(text.length() - 3);
                Assert.assertEquals(actualCountryCode, countryCode, "");

                // OR
                Assert.assertTrue(text.trim().endsWith(countryCode));
            }
            System.out.println("Verified country code in all search results: " + countryCode);
        } catch (Exception e) {
            System.err.println("Failed to verify country code in search results");
        }
    }
}

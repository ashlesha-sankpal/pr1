package stepDef;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import core.DriverTest;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CareersPage;
import pages.HomePage;
import pages.LoginPage;
import pages.UniversityTalentPage;
							//inheritance
public class StepDefinition extends DriverTest{

	//WebDriver driver=DriverTest.driver;
	// Encapsulated here we uesd enacapsulation
	private HomePage homePage;
	private LoginPage loginPage;
	private CareersPage careersPage;
	private UniversityTalentPage universityTalentPage;
	
	
    @Given("User fill the sign up from with:")
    public void fill_sign_up_form(DataTable dataTable){
        // Key, Value
        Map<String, String> userInfo = dataTable.asMap();

        loginPage = new LoginPage(driver);
//Example
        loginPage.sendUsername( userInfo.get("Name") );//loginPage.sendUsername(envconfig.getUserName);

        loginPage.sendPassword(userInfo.get("Last Name"));

        loginPage.sendUsername( userInfo.get("Mobile") );

        loginPage.sendPassword(userInfo.get("Address"));
    }
	
	
	;
	//@Given("User logged in to allipcation using userName {string} and password {string}")
	@Given("User logged in to allipcation using userName and password ")
    public void login(String userName,String password ) {
        // login
        homePage = new HomePage(driver);
        homePage.clickOnSignInButton();

//        loginPage = new LoginPage(driver);
//        loginPage.sendUsername(userName);
      loginPage.sendUsername(envconfig.getUserName());
//        loginPage.clickOnContinueButton();
//        loginPage.sendPassword(password);
      loginPage.sendPassword(envconfig.getPassword());

//        loginPage.clickOnContinueButton();
    }

    @Given("User click on Careers option")
    public void user_click_on_carrer_option() {
        homePage = new HomePage(driver);
        homePage.clickOnCareers();
    }

    @Given("User click on View open jobs under Opportunities for students")
    public void view_open_jobs() {
        careersPage = new CareersPage(driver);
        careersPage.OpenStudentsOpportunities(null);
    }

    @When("User select country of region as China")
    public void select_country() {
        universityTalentPage = new UniversityTalentPage(driver);
        universityTalentPage.selectCountry("China");
    }

    @When("User select city as Biging")
    public void select_city() {
        universityTalentPage = new UniversityTalentPage(driver);
        universityTalentPage.selectCity("Biging");
    }

    @Then("Verify that all the results should have county code 'CHI' and city name 'Biging'")
    public void verify_search_result() {
        UniversityTalentPage universityTalentPage = new UniversityTalentPage(driver);
        universityTalentPage.verifySearchResult("CHI");
    }
}

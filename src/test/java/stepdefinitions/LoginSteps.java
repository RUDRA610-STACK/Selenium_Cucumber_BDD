package stepdefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utility.BrowserManager;

public class LoginSteps {
	WebDriver driver=BrowserManager.driver;
	LoginPage login;
	@Given("user navigate to login page")
	public void user_navigate_to_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("user navigate to login page");
		driver.get("https://www.saucedemo.com/");
	}

	@When("^user enter (.*) and (.*)$")
	public void user_enter_standard_user_and_secret_sauce(String username, String password) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("user enter credentials");
		login=new LoginPage(driver);
		login.enterUsernameAndPassword(username, password);
	}

	@And("click login")
	public void click_login() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("click login");
		login.clickLogin();
	}

	@Then("logged in successful")
	public void logged_in_successful() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("logged in successful");
	}

}

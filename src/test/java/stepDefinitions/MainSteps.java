package stepDefinitions;

import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MainSteps {
	@Given("User is on NetBanking landing page")
	public void user_is_on_net_banking_landing_page() {
	    // Write code here that turns the phrase above into concrete actions
          System.out.println("User is on NetBanking landing page");
	}
	@Given("when user is on default register page")
	public void when_user_is_on_default_register_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("user is on default register page");
	}
	@When("user sign up into application")
	public void user_sign_up_into_application(List <String> data) {
	    System.out.println(data.get(0));
	    System.out.println(data.get(1));
	    System.out.println(data.get(2));
	    System.out.println("helo code is changed somewhere");
	    //System.out.println(data.get(3));

	}
	@When("^User login into application with username (.+) and password (.+) combination$")
	public void user_login_into_application_with_username_and_password_combination(String username, String password) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("username = " +username+ " and password = " + password );
	    
	}

//	@When("User login into application with username {string} and password {string} combination")
//	public void user_login_into_application_with_username_and_password_combination(String username, String password) {
//	    // Write code here that turns the phrase above into concrete actions
//		System.out.println("username = " +username+ " and password = " + password );
//	    
//	}

	@When("User login into application with username {string} and password {string}")
	public void user_login_into_application_with_username_and_password(String username, String password) {
    // Write code here that turns the phrase above into concrete actions
       System.out.println("username = " +username+ " and password = " + password );
	}
	@Then("Home page is displayed")
	public void home_page_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
        System.out.println("Home page is displayed");
	}
	@Then("Cards are displayed")
	public void cards_are_displayed() {
	    // Write code here that turns the phrase above into concrete actions
        System.out.println("Cards are displayed");
	}
@Given("set up the entries in database")
public void set_up_data() {
	System.out.println("***************************");
	System.out.println("entries are set in database");
	}
@When("launch the browser from config variables")
public void launchBrowser() {
	System.out.println("chrome is launched");
}
@When("hit the home page url of banking site")
public void hitUrl() {
	System.out.println("hoge page url is clicked");
}

	
	
	
}

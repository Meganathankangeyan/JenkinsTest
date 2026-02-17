package step_definitions;


import java.awt.AWTException;
import java.time.Duration;

import browserSetup.Browsers;
import common_functions.CommonFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageLocators.LoginPageLocators;

public class LoginPage extends Browsers{
    
	
	LoginPageLocators lp;
	CommonFunctions cf = new CommonFunctions();
	
	@Given("the user is on the login page")
	public void the_user_is_on_the_login_page() throws AWTException {
	    driver.get("http://localhost:9999/LogilabSDMS/Home.html");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    lp = new LoginPageLocators(driver);
	    System.out.println(" Browser Launched succesfully");
	}

	@When("the user clicks the login button")
	public void the_user_clicks_the_login_button() {
	   cf.insertText(lp.getUsername_method(), "Administrator");
	   cf.insertText(lp.getPass_method(), "1234");
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   cf.click(lp.getLogin_btn_method());
	}

	@Then("the login should be successful")
	public void the_login_should_be_successful() {
	   String actualTitle = driver.getTitle();
	   String expectedTitle = "SDMS - Login";
	   Assert.assertEquals(expectedTitle, actualTitle);
	   System.out.println("User entered into HomePage");
	}
}

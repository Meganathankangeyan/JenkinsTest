package pageLocators;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class LoginPageLocators {
	
	WebDriver driver;
	
	public LoginPageLocators(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "login_username")
	private WebElement username_id;
	
	@FindBy(id="login_pwd")
	private WebElement pass_id;
	
	@FindBy(xpath="//span[.='More Information']")
	private WebElement more_info_xpath;
	
	@FindBy(xpath="//span[@multilingual='login']")
	private WebElement login_btn_xpath;
	
	public WebElement getUsername_method() {
		return username_id;
	}

	public WebElement getPass_method() {
		return pass_id;
	}

	public WebElement getMore_info_method() {
		return more_info_xpath;
	}

	public WebElement getLogin_btn_method() {
		return login_btn_xpath;
	}

}

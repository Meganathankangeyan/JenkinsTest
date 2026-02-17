package hookspackage;

import browserSetup.Browsers;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends Browsers{
	
	@Before
	public void launchBrowser() {
		Browsers.browserTearUp("chrome");
	}
	
	@After
	public void quitBrowser() {
		Browsers.browserTearDown();
	}

}

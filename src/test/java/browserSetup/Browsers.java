package browserSetup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Browsers {
	
	public static WebDriver driver;
	
	public static void browserTearUp(String browser) {

		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")){
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		else {
			throw new IllegalArgumentException("Browser not supported: " + browser);
		}
		driver.manage().window().maximize();
	}
	
	
	public static void browserTearDown() {
		if(driver != null) {
			driver.quit();
		}
	}
}

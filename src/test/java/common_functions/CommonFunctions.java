package common_functions;

import java.util.Set;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import browserSetup.Browsers;


public class CommonFunctions extends Browsers{
	
	
	public void insertText(WebElement element, String text) {
		element.sendKeys(text);
	}
	
	public void click(WebElement element) {
		element.click();
	}
	
	public void getAlert() {
		driver.switchTo().alert();
	}
	
	public void handlingWindow() {
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		
		for(String win : child) {
			if(!parent.equals(win)) {
				driver.switchTo().window(win);
			}
		}
	}
	
	public void dropdown(WebElement element, int value) {
		Select s = new Select(element);
		s.selectByIndex(value);
	}

}

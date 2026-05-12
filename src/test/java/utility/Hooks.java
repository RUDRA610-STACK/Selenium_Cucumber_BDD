package utility;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	BrowserManager browser=new BrowserManager();
	@Before
	public void setup() {
		browser.openBrowser();
	}
	@After
	public void tearDown() {
		browser.closeBrowser();
	}
}

package utils;

import java.util.Arrays;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseTest {

	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected BrowserContext context;

	@BeforeMethod
	public void setUp() {

		playwright = Playwright.create();
		browser = playwright.chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList("--start-maximized")));
		context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null)
				.setPermissions(Arrays.asList("clipboard-read", "clipboard-write", "camera", "microphone")));
		page = context.newPage();

	}

	@AfterMethod
	public void tearDown() {

		browser.close();
		playwright.close();

	}

}

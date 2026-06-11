package pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

import org.testng.Assert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DashboardPage {

	private Page page;

	public DashboardPage(Page page) {

		this.page = page;

	}

	public void verifyHumee() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				"D:\\AdHash\\AdHashHumeeProject\\src\\test\\resources\\testdata.properties");
		prop.load(fis);

		String humeeRole = prop.getProperty("humeeRole");

		Locator verifyLiveHumee = page.locator("text=" + humeeRole);
		verifyLiveHumee.waitFor();
		String textContent = verifyLiveHumee.textContent();
		System.out.println(verifyLiveHumee.textContent());
		
		boolean visible = verifyLiveHumee.isVisible();
		assert verifyLiveHumee.isVisible();
		boolean equals = textContent.trim().equals(humeeRole);
		assert textContent.trim().equals(humeeRole);
		
		// Screenshot
		page.screenshot(
				new Page.ScreenshotOptions().setPath(Paths.get("screenshots/YourLiveHumees.png")).setFullPage(true));

	}

}

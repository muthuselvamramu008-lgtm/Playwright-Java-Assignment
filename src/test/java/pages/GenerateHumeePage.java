package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class GenerateHumeePage {

	private Page page;

	public GenerateHumeePage(Page page) {

		this.page = page;
	}

	public void generateHumee() {

		// Popup screen - Customize your embedded widget to be Opened
		Locator popupWidget = page.locator("text=Customize your embedded widget");
		popupWidget.waitFor();
		System.out.println(popupWidget.textContent());

		// Uncheck - Authentication – Sends OTP to verify user
		page.locator("text=Authentication - Sends OTP to verify user").click();

		// Enter a Greeting Message.
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Greeting Text"))
				.fill("Hello, Welcome! How can I help you?");

		// Click Generate Humee
		page.locator("//button[contains(text(),'Generate Humee')]").click();

	}

}

package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class WidgetPage {

	private Page page;

	public WidgetPage(Page page) {
		this.page = page;
	}

	public void selectWidget() {

		// Popup screen - Complete these steps to create humee
		Locator popupSteps = page.locator("text=Complete these steps to create humee");
		popupSteps.waitFor();
		System.out.println(popupSteps.textContent());

		// Selecting widget option and clicking Setup
		page.locator(".progress-step").last().click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Setup")).click();

	}

}

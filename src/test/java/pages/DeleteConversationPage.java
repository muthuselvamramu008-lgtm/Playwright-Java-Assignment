package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

public class DeleteConversationPage {

	private Page page;

	public DeleteConversationPage(Page page) {

		this.page = page;
	}

	public void deleteConversation() {

		// Clicking Conversations Menu
		Locator nthConversations = page.locator(".nav-menu-btn", new Page.LocatorOptions().setHasText("Conversations"));
		nthConversations.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		nthConversations.click(new Locator.ClickOptions().setForce(true));
		System.out.println(nthConversations.textContent());

		// open the conversation created in the previous test
		Locator openLastChat = page.getByText("Click to open").first();
		page.waitForSelector("text=Click to open");
		openLastChat.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		openLastChat.click(new Locator.ClickOptions().setForce(true));

		// Verify Transcript
		Locator byText = page.getByText("Yes it was very well");
		byText.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		assert byText.isVisible();
		assert byText.textContent().trim().equals("Yes it was very well");
		System.out.println(byText.textContent());

		// Return to the Conversation Library
		page.locator("//button[@class='back-btn-details']").click();

		// Delete the conversation
		page.getByTitle("Delete conversation").first().click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Yes, Delete")).click();

		// Verify that the conversation is deleted successfully.
		Locator verifyDeleted = page.getByText("Conversation deleted");
		page.waitForSelector("text=Conversation deleted successfully!");
		assert verifyDeleted.isVisible();
		assert verifyDeleted.textContent().trim().equals("Conversation deleted successfully!");
		System.out.println(verifyDeleted.textContent());
	}
}

package pages;

import java.nio.file.Paths;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ConversationPage {

	private Page page;
	protected BrowserContext context;

	public ConversationPage(Page page) {

		this.page = page;
	}

	// Copy URL
	public String copyUrl() {
		page.getByTitle("Copy link").first().click();
		page.getByTitle("Copy Link", new Page.GetByTitleOptions().setExact(true)).click();
		return page.evaluate("navigator.clipboard.readText()").toString();

	}

	// Open New TAB
	public Page openConversation(String url) {

		Page page2 = page.context().newPage();

		page2.navigate(url);

		return page2;

	}

	public void startConversation(Page page2) {

		page2.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Enter")).click();
		page2.waitForLoadState();
		page2.getByTitle("View transcript").click();

		// 1st Message
		Locator txtMsg = page2.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type your message..."));
		txtMsg.click();
		txtMsg.fill("Hi John");
		txtMsg.press("Enter");
		page2.waitForSelector("text=Hi John");
		
		// 2nd Message
		txtMsg.click();
		txtMsg.fill("How was the day?");
		txtMsg.press("Enter");
		page2.waitForSelector("text=How was the day?");

		// 3rd Message
		txtMsg.click();
		txtMsg.fill("Yes it was very well");
		txtMsg.press("Enter");
		page2.waitForSelector("text=Yes it was very well");

		// Close the call
		page2.getByTitle("Exit call").click();
		page2.close();

	}

}

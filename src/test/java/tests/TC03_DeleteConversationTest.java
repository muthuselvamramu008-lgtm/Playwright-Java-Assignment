package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import pages.DeleteConversationPage;
import pages.LoginPage;
import utils.BaseTest;

public class TC03_DeleteConversationTest extends BaseTest {

	@Test
	public void DeleteConversation() {
		LoginPage login = new LoginPage(page);
		login.login();

		DeleteConversationPage delete = new DeleteConversationPage(page);
		delete.deleteConversation();
	}

}

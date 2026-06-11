package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import pages.ConversationPage;
import pages.LoginPage;
import utils.BaseTest;

public class TC02_ConversationTest extends BaseTest {

	@Test
	public void ConversationConnect() {

		LoginPage login = new LoginPage(page);
		login.login();

		ConversationPage cp = new ConversationPage(page);
		String url = cp.copyUrl();

		Page conversationTab = cp.openConversation(url);

		cp.startConversation(conversationTab);

	}

}

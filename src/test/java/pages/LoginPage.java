package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;

public class LoginPage {

	private Page page;

	public LoginPage(Page page) {

		this.page = page;

	}

	public void login() {

		page.navigate("https://dashboardstaging.humee.io/");

		// Login
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("(770) 755-")).fill("6664446664");
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("SIGN IN")).click();

		// Skip Captcha
		System.out.println("Please solve the CAPTCHA and press Enter...");
		new java.util.Scanner(System.in).nextLine();

		// OTP
		page.locator("#otp-0").fill("1");
		page.locator("#otp-1").fill("2");
		page.locator("#otp-2").fill("3");
		page.locator("#otp-3").fill("4");
		page.locator("#otp-4").fill("5");
		page.locator("#otp-5").fill("6");
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("VERIFY")).click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
	}

}

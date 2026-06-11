package pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.regex.Pattern;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CreateHumeePage {

	private Page page;
	public String role;

	public CreateHumeePage(Page page) {
		this.page = page;
	}

	public void createHumee() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("D:\\AdHash\\AdHashHumeeProject\\src\\test\\resources\\testdata.properties");
		prop.load(fis);

		String humeeRole = prop.getProperty("humeeRole");

		// Twin dropdown
		page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Choose a Twin$"))).first()
				.click();
		page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("Twin-1780928381215")).click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Select")).click();

		// Humee Name
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter a name for your Humee"))
				.fill("John Mathew");

		// Humee Role
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter a role for your Humee")).click();
		page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Marketing Manager enrepreneurs$"))).first()
				.click();

//		// Capturing Humee Role to verify in live Humees Section Steps 11
//		Locator roleInput = page.locator("input[placeholder='Enter a role for your Humee']");
//		String role = roleInput.inputValue();

		// System Prompt
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("e.g. You are a curious"))
				.fill("You are well trained person");

		// Upload PDF
		page.getByText("Upload supported documents or add public website URLs so your Humee can answer").click();

		Locator uploadPDF = page.locator("id=knowledgeBaseUpload");
		uploadPDF.setInputFiles(Paths.get("D:\\AdHash\\AdHashHumeeProject\\src\\test\\resources\\Sample.pdf"));

		// Verify upload completion

		Locator readyText = page.locator("text=Processing: Ready");
		readyText.waitFor(new Locator.WaitForOptions().setTimeout(180000));
		page.waitForSelector("text=Processing: Ready");
		System.out.println(readyText.textContent());

		// Save Upload page
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save Knowledge Base")).click();

		// Click Create Humee
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Create Humee →")).click();

	}

}

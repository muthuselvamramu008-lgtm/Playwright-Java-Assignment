package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.CreateHumeePage;
import pages.DashboardPage;
import pages.GenerateHumeePage;
import pages.LoginPage;
import pages.WidgetPage;
import utils.BaseTest;

public class TC01_CreateHumeeTest extends BaseTest {

	@Test
	public void createHumeeFlow() throws IOException {

		LoginPage login = new LoginPage(page);
		login.login();

		CreateHumeePage humee = new CreateHumeePage(page);
		humee.createHumee();

		WidgetPage widget = new WidgetPage(page);
		widget.selectWidget();

		GenerateHumeePage generate = new GenerateHumeePage(page);
		generate.generateHumee();

		DashboardPage verify = new DashboardPage(page);
		verify.verifyHumee();


	}

}

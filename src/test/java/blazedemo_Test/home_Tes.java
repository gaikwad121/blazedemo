package blazedemo_Test;

import org.testng.annotations.Test;

import base.BaseTest;
import blazedemo_Pages.home_Page;

public class home_Tes extends BaseTest {

	@Test(priority=0)
	void homeTest() {
	home_Page hp= new home_Page(driver);
	hp.homeBtn();
	hp.credentials();
	hp.login();
	}
	@Test(priority=1)
	void forgatepass() throws InterruptedException {
		home_Page hp= new home_Page(driver);
		hp.homeBtn();

 hp.forpass();
 hp.emailId();
 hp.restpass();
	}
}

package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.LandingPage;

public class MainTest extends BaseTest{
	
	@Test
	public void geturl() throws IOException {
		
		LandingPage land = new LandingPage(driver);
		land.login();
	}

}

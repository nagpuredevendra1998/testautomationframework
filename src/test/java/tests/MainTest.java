package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.LandingPage;
import pages.VacancyCheck;

public class MainTest extends BaseTest{
	
	@Test
	public void LoginTest() throws IOException {
		
		LandingPage land = new LandingPage(driver);
		land.login();
	}
	
	@Test
	public void vacancycheckTest() {
		VacancyCheck vac = new VacancyCheck(driver);
		vac.checkvacancy();
		
	}

}

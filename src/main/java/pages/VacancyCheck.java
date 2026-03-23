package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ReusableCode;

public class VacancyCheck extends ReusableCode{
	WebDriver driver;
	
	public VacancyCheck(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//button[@class='oxd-icon-button oxd-icon-button--info orangehrm-report-icon']")
	WebElement myActions;
	@FindBy(xpath="//a[contains(text(),'Vacancies')]")
	WebElement vacanciesBTn;
	@FindBy(xpath="//i[@class='oxd-icon bi-caret-up-fill']")
	WebElement vacancylist;
	
	
	@FindBy(xpath="(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])[1]")
	WebElement jobtitle;
	
	
	
	public void checkvacancy() {
		waitsforelements(myActions);
		myActions.click();
		waitsforelements(vacanciesBTn);
		vacanciesBTn.click();
		
		jobtitle.click();
		
	}
	

	

}

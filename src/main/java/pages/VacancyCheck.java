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
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	WebElement addbtn;
	
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[1]")
	WebElement vacancy_name;
	
	@FindBy(xpath="//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")
	WebElement Job_title;
	
	@FindBy(xpath="//div[@role='option']")
	List<WebElement> options;
	
	@FindBy(xpath="//textarea[@placeholder='Type description here']")
	WebElement description;
	
	@FindBy(xpath="//div[@class='oxd-autocomplete-wrapper']")
	WebElement Hirirngmanager;
	
	
	
	
	public void checkvacancy() {
		waitsforelements(myActions);
		myActions.click();
		waitsforelements(vacanciesBTn);
		vacanciesBTn.click();
		waitsforelements(addbtn);
		addbtn.click();
		vacancy_name.sendKeys("qa etl tester");
		Job_title.click();
		
		for (WebElement title :options) {
			if(title.getText().equals("QA Engineer")) {
				title.click();
			
			}
		}
		description.sendKeys("Qa Tester");
		Hirirngmanager.sendKeys("Thomas Kutty Benny");
		
		
	}
	
	
	

	

}

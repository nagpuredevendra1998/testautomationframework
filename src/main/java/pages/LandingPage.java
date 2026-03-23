package pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ReusableCode;

public class LandingPage extends ReusableCode{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) throws IOException {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		super.readProperties();
		
	}
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement username;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginBtn;
	
	
	
	public void login() {
		driver.get(url);
		waitsforelements(username);
		username.sendKeys(Uname);
		waitsforelements(password);
		password.sendKeys(Pass);
		loginBtn.click();
	}

}

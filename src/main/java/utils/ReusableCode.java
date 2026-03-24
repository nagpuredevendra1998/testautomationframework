package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableCode {
	
	public static String Uname;
	public static String Pass;
	public static String url;
	WebDriverWait wait;
	WebDriver driver;
	
	public ReusableCode(WebDriver driver) {
		this.driver = driver;
	}
	
	
	public void readProperties() throws IOException {
		FileInputStream file = new  FileInputStream ("C:\\Users\\Lenovo\\eclipse-workspace1\\gitsampleproject\\src\\test\\resources\\testdata.properties");
		Properties prop = new Properties();
		prop.load(file);
		
		url=prop.getProperty("site");
		Uname=prop.getProperty("Username");
	    Pass=prop.getProperty("Password");
	}
	
	public  void waitsforelements(WebElement element) {
		
		wait = new WebDriverWait(driver,Duration.ofSeconds(8));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	

}

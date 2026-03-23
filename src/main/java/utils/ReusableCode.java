package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReusableCode {
	
	public static String Uname;
	public static String Pass;
	public static String url;
	
	
	public void readProperties() throws IOException {
		FileInputStream file = new  FileInputStream ("C:\\Users\\Lenovo\\eclipse-workspace1\\gitsampleproject\\src\\test\\resources\\testdata.properties");
		Properties prop = new Properties();
		prop.load(file);
		
		url=prop.getProperty("site");
		Uname=prop.getProperty("Username");
	    Pass=prop.getProperty("Password");
	}

}

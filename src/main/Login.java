package main;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import PageObject.Actions;
import PageObject.Assertions;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;

public class Login extends Actions {
	String Username= "Admin";
	String Password="admin123";
	@BeforeTest
	public void Setup() {
		maximizeBrowser();
	}
	@Test(description="validate that user can login to website")
	public void loginFunctionality() {
		VisitOrangeHRMWebsite();
		TypeUserNameInUserNameFeild(Username);
		TypePasswordInPasswordFeild(Password);
		ClickLoginButton();
		
	}
	@AfterTest
	public void afterTest() {
		CloseDriver();
	}

}

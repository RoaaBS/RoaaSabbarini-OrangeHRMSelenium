package main;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import PageObject.Actions;
import PageObject.Assertions;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
public class AddEmployee extends Actions{
	Assertions assertion=new Assertions();
String FirstName="Ro";
String LastName="R";
String ID="200020";

		@BeforeTest
		public void setup() {
			maximizeBrowser();
		     LoginToOrangeHRM();
	    }

	    public void LoginToOrangeHRM() {
	        VisitOrangeHRMWebsite();

	        TypeUserNameInUserNameFeild("Admin");

	        TypePasswordInPasswordFeild("admin123");

	        ClickLoginButton();
	    }
			
		
	@Test(description="validate that user can add Employee")
	public void AddEmployeeFunctionality() {
		ClickOnPIM();
		ClickOnAddEmployee();
		TypeEmployeeFirstName(FirstName);
		TypeEmployeeLastName(LastName);
		TypeEmployeeID(ID);
		ClickOnSave();
		assertion.CheckEmployeeIsAdded();
	}
	@AfterTest
	public void AfterTest(){
		CloseDriver();

	}

	
	
	
	
	
	
	
}

package main;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;
	import org.testng.annotations.AfterTest;
	import PageObject.Actions;
	import PageObject.Assertions;

	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeSuite;

public class Search extends Actions {
		Assertions assertion=new Assertions();
	String FirstName="Ro";
	String LastName="R";
	String ID="200020";
	String Name="Rlll";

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
				
			
		@Test(description="validate that user can search of  Employee")
		public void AddEmployeeFunctionality() {
			ClickOnPIM();
			TypeEmployeeName(Name);
			ClickOnSearch();
			assertion.CheckSearchEmployeeIsNotFound();
	
		}
		@AfterTest
		public void AfterTest(){
			CloseDriver();

		}
}

package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Support.constant;

public class Actions implements constant {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

    public void maximizeBrowser() {
        driver.manage().window().maximize();
    }

    public void VisitOrangeHRMWebsite() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    public void TypeUserNameInUserNameFeild(String myUserName) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        ).sendKeys(myUserName);
    }

    public void TypePasswordInPasswordFeild(String myPassword) {
    	 WebElement password =  wait.until(
            ExpectedConditions.visibilityOfElementLocated(
            		By.name("password")));
    			 password.clear();
    	 password.sendKeys(myPassword);
    }



  

    public void ClickLoginButton() {

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.className("orangehrm-login-button")
            )
        ).click();
    }

    
              public void ClickOnPIM() {
            	  wait.until(ExpectedConditions.elementToBeClickable(
       By.xpath("//span[text()='PIM']")
   )).click();  }

              public void ClickOnAddEmployee() {

            	    wait.until(
            	        ExpectedConditions.elementToBeClickable(
            	            By.xpath("//a[text()='Add Employee']")
            	        )
            	    ).click();
            	}
              public void TypeEmployeeFirstName(String firstName) {
            	  wait.until(
              	        ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys(firstName);
                                              }
              public void TypeEmployeeLastName(String lastName) {
            	    wait.until(
            	        ExpectedConditions.visibilityOfElementLocated(
            	            By.name("lastName")
            	        )
            	    ).sendKeys(lastName);
            	}
              
              public void TypeEmployeeID(String ID){
            	  driver.findElement(By.className("oxd-input")).sendKeys(ID); }
              public void ClickOnSave() {
            		    wait.until(
            		        ExpectedConditions.elementToBeClickable(
            		            By.cssSelector("button[type='submit']")
            		        )
            		    ).click();
            		}
              public void TypeEmployeeName(String firstName) {
            	    wait.until(
            	        ExpectedConditions.visibilityOfElementLocated(
            	            By.cssSelector("input[placeholder='Type for hints...']")
            	        )
            	    ).sendKeys(firstName);
            	}
              
              public void ClickOnSearch() {
            	  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[type='submit']"))).click();
              }
                                             
    public void CloseDriver() {
        driver.quit();
    }
}
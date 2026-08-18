package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Support.constant;

public class Assertions implements constant {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public void CheckMessageBarIsContain() {

        String Message = driver
                .findElement(By.xpath("//*[@id=\"form\"]/div/div/div/p"))
                .getText();

        Assert.assertEquals(
                Message,
                "Congratulations! Your order has been confirmed!",
                "Test is not matching"
        );
    }

    public void CheckEmployeeIsAdded() {

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-toast-content")
                )
        );

        String Message = message.getText();

        Assert.assertTrue(
                Message.contains("Successfully Saved"),
                "Employee was not added successfully"
            );
    }
    
    public void CheckSearchEmployeeIsNotFound() {
    	WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-toast-content")
                )
        );

        String Message = message.getText();

        Assert.assertTrue(
                Message.contains("No Records Found"),
                ""
            );
    	
    }

    
}
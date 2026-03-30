package com.pageObjects;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.demoblaze.base.BasePage;
import com.demoblaze.util.EmailService;

public class ContactPage extends BasePage {
	
	WebDriver driver;
	public ContactPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
	}
	
	
	@FindBy(xpath="//*[@id=\"recipient-email\"]")
	WebElement contactEmail;
	
	@FindBy(xpath="//*[@id=\"recipient-name\"]")
	WebElement contactName;
	
	@FindBy(xpath="//*[@id=\"message-text\"]")
	WebElement message;
	
	@FindBy(xpath="//*[@id=\"exampleModal\"]/div/div/div[3]/button[2]")
	WebElement sendMsg;
	
	
	public void setContactEmail(String cEmail)
	{
		contactEmail.sendKeys(cEmail);
	}
		
	
	public void setContactName(String cName)
	{
		contactName.sendKeys(cName);

    }
	
	public void setMessage(String cMsg)
	{
		message.sendKeys(cMsg);
	}
	
	public void clickSendMessage()
	{
		sendMsg.click();
		handleAlert();
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String enteredEmail = (String) js.executeScript("return document.getElementById('recipient-email').value;");
		EmailService.sendConfirmationEmail("pavijnv2002@gmail.com");
	}
	public void handleAlert() {
		
		if (driver == null) {
	        System.out.println("Driver is null! Cannot proceed with handling the alert.");
	        return;
	    }
		try {
          
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));  // Increased timeout
            wait.until(ExpectedConditions.alertIsPresent()); 
            Thread.sleep(2000);

            
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert Text: " + alert.getText());
            alert.accept();
           
            System.out.println("Alert accepted.");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            
            js.executeScript("$('#exampleModal').modal('hide');"); 
            js.executeScript("location.reload = function() {};"); 
            
           
        } catch (Exception e) {
            
            System.out.println("Error while handling the alert: " + e.getMessage());
            e.printStackTrace();
		}


}}
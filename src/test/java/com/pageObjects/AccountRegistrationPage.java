package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.demoblaze.base.BasePage;

public class AccountRegistrationPage extends BasePage {
		WebDriver driver;
		
		public AccountRegistrationPage(WebDriver driver) {
			super(driver);
		}
		
@FindBy(xpath="//*[@id=\"sign-username\"]")
WebElement txtUserName;

@FindBy(xpath="//*[@id=\"sign-password\"]")
WebElement txtPassword;


@FindBy(xpath="//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")
WebElement btnSignIn;

public void setUserName(String fname) {
	txtUserName.sendKeys(fname);
}

public void setPassword(String pwd) {
	txtPassword.sendKeys(pwd);
}

public void clickSignIn() {
	btnSignIn.click();
}

}

package com.pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.demoblaze.base.BasePage;
public class HomePage extends BasePage {
	
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}

@FindBy(xpath="//*[@id=\"signin2\"]")
WebElement lnksignIn;

@FindBy(xpath="//*[@id=\"login2\"]")
WebElement lnkLogin;

@FindBy(xpath="//*[@id=\"navbarExample\"]/ul/li[2]/a")
WebElement lnkContact;

@FindBy(xpath = "//*[@id=\"cartur\"]")
WebElement lnkCart;

@FindBy(xpath = "//*[@id=\"tbodyid\"]/div[1]/div/div/h4/a")
WebElement lnktoProduct;

@FindBy(xpath = "//*[@id=\"logout2\"]")  
WebElement lnklogoutButton;

public void clickSignIn() {
    lnksignIn.click();
}
public void clickLogIn() {
    lnkLogin.click();
}
public void clickContact() {
	lnkContact.click();
}
public void clickCart() {
	lnkCart.click();
}
public void clickProduct() {
	lnktoProduct.click();
}
public String clickLogout(String lnkLogout) {
 	 return lnkLogout = "//*[@id=\\\"logout2\\\"]";
}
public boolean isLogoutButtonDisplayed() {
    return lnklogoutButton.isDisplayed();
}


}

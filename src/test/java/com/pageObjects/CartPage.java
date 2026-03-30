package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.demoblaze.base.BasePage;

public class CartPage extends BasePage {
	
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath="//*[@id=\"page-wrapper\"]/div/div[2]/button")
	WebElement placeOrder;
	
	@FindBy(xpath = "//*[@id=\"name\"]")
	WebElement name;
	
	@FindBy(xpath = "//*[@id=\"country\"]")
	WebElement country;
	
	@FindBy(xpath = "//*[@id=\"city\"]")
	WebElement city;
	
	@FindBy(xpath = "//*[@id=\"card\"]")
	WebElement creditCard;
	
	@FindBy(xpath = "//*[@id=\"month\"]")
	WebElement month;
	
	@FindBy(xpath = "//*[@id=\"year\"]")
	WebElement year;
	
	@FindBy(xpath = "//*[@id=\"orderModal\"]/div/div/div[3]/button[2]")
	WebElement purchaseOrder;
	
	public void setName(String caName) {
		
		name.sendKeys(caName);
	}
	public void setCountry(String caCountry) {
		
		country.sendKeys(caCountry);
	}
	public void setCity(String caCity) {
		city.sendKeys(caCity);
		
	}
	public void setCreditCard(String caCredit) {
		creditCard.sendKeys(caCredit);
		
	}
	public void setMonth(String caMonth) {
		month.sendKeys(caMonth);
		
	}
	public void setYear(String caYear) {
		year.sendKeys(caYear);
	}
	
	public void clickPlaceOrder() {
		placeOrder.click();
	}
	public void clickPurchase() {
		purchaseOrder.click();
	}
    
}

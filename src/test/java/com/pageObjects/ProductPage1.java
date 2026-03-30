package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.demoblaze.base.BasePage;

public class ProductPage1 extends BasePage {
	
	WebDriver driver;
	public ProductPage1(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//*[@id=\"tbodyid\"]/div[2]/div/a")
	WebElement addToCart;
	
	public void clickAddToCart() {
		addToCart.click();
	}
	
	
}

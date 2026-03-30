package com.testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.pageObjects.HomePage;
import com.pageObjects.ProductPage1;

public class TC005_AddToCartTest {
	public WebDriver driver;
	
	@BeforeClass
	public void setup() {
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
		
	}
	
	@Test
	public void add_to_cart() {
		
		HomePage hp = new HomePage(driver);
		hp.clickProduct();
		
		ProductPage1 pp1 = new ProductPage1(driver);
		pp1.clickAddToCart();
		
		
	}
	

}

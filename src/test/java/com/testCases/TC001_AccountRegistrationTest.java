package com.testCases;



import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.pageObjects.AccountRegistrationPage;
import com.pageObjects.HomePage;

public class TC001_AccountRegistrationTest {
	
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
	public void verify_account_registration() {
		
		HomePage hp = new HomePage(driver);
		hp.clickSignIn();
		
		AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
		regPage.setUserName("tgsbng");
		regPage.setPassword("12345");
		regPage.clickSignIn();
		System.out.println("Title of the page :" +driver.getTitle());
		 

		
	}
	
	

}

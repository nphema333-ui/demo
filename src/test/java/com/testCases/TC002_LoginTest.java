package com.testCases;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.dataReader.DataReaderJSON;
import com.pageObjects.HomePage;
import com.pageObjects.LoginPage;
import com.screenshots.ScreenshotListener;
@Listeners(ScreenshotListener.class) 
public class TC002_LoginTest {
	
	public WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}


	@Test(dataProvider = "getLoginData")
	
	public void verify_account(HashMap<String, String> input) {
	    HomePage hp = new HomePage(driver);
	    hp.clickLogIn();

	    LoginPage lg = new LoginPage(driver);
	    lg.setUserName(input.get("username"));
	    lg.setPassword(input.get("password"));
	    lg.clickLogin();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    try {
	        WebElement logoutButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='logout2']")));
	        Assert.assertTrue(logoutButton.isDisplayed(), "Login failed - Logout button not displayed.");
	        System.out.println("Login successful for user: " + input.get("username"));
	    } catch (Exception e) {
	        System.out.println("Login failed for user: " + input.get("username"));

	        try {
	            WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Invalid')]")));
	            Assert.assertTrue(errorMessage.isDisplayed(), "Error message for invalid login not displayed.");
	            System.out.println("Login Error Message: " + errorMessage.getText());
	        } catch (Exception ex) {
	      
	            System.out.println("Login failed with no visible error message.");
	            Assert.fail("Login failed with no visible error message or logout button.");
	        }
	    }
	}


	@DataProvider
	public Object[][] getLoginData() throws IOException {
		DataReaderJSON dataread = new DataReaderJSON();

		List<HashMap<String, String>> data = dataread.getJsonDataToMap(System.getProperty("user.dir") + "/src/test/java/com/dataReader/LoginData.json");

		Object[][] testData = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			testData[i][0] = data.get(i);
		}

		return testData;
	}
}

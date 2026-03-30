package com.testCases;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.baseTest.BaseTest;
import com.dataReader.DataReaderJSON;
import com.demoblaze.util.EmailService;
import com.pageObjects.CartPage;
import com.pageObjects.HomePage;
import com.screenshots.ScreenshotListener;

@Listeners(ScreenshotListener.class) 
public class TC004_CartTest extends BaseTest {
public	WebDriver driver;
private String screenshotPath;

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
	@Test(dataProvider = "getCartData" )
	public void place_order_from_cart(HashMap<String,String> input) {
		
		HomePage hp = new HomePage(driver);
		hp.clickCart();
		
		CartPage cp = new CartPage(driver);
		cp.clickPlaceOrder();
		
		cp.setName(input.get("name"));
		cp.setCountry(input.get("country"));
		cp.setCity(input.get("city"));
		cp.setCreditCard(input.get("creditCard"));
		cp.setMonth(input.get("month"));
		cp.setYear(input.get("year"));
		
		cp.clickPurchase();
		
		
		screenshotPath = "./screenshots/" + "place_order_from_cart.png";
		EmailService.sendOrderConfirmationEmail("pavijnv2002@gmail.com", screenshotPath);
		
		
	}
	@DataProvider
	public Object[][] getCartData() throws IOException {
		DataReaderJSON dataread = new DataReaderJSON();

		List<HashMap<String, String>> data = dataread.getJsonDataToMap(System.getProperty("user.dir") + "/src/test/java/com/dataReader/CartData.json");

		Object[][] testData = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			testData[i][0] = data.get(i);
		}

		return testData;
	}

}

package com.DataProviderTestNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
	WebDriver driver;

	@Test(dataProvider = "EasyCalculation")

	public void Browser(String UserName, String Password) throws Exception {
		driver = new ChromeDriver();
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys(UserName);
		driver.findElement(By.id("log_password")).sendKeys(Password);
		driver.findElement(By.xpath("//*[@id=\"log_frm\"]/div[4]/input[1]")).click();
		Thread.sleep(1000);

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();

	}

	@DataProvider(name = "EasyCalculation")
	public Object[][] passData() {
		Object[][] data = new Object[3][2];
		data[0][0] = "9233737839";
		data[0][1] = "Sahil12124";

		data[1][0] = "7686886888";
		data[1][1] = "Ajhgdjas238";

		data[2][0] = "6486868483";
		data[2][1] = "gediagjasdcuja3773";

		return data;

	}

}

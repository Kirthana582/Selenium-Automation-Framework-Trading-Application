package com.orca.order.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.orca.order.utils.DriverFactory;

public class BaseTest {
	protected WebDriver driver;

	@BeforeClass
	public void setUp() {
		driver = DriverFactory.getDriver();
	}

//	 @AfterClass
//   public void TearDown() {
//	   driver=DriverFactory.quitDriver();
//   }
	

}

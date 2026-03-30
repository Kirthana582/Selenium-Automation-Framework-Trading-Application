package com.orca.order.tests;

import java.util.Scanner;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.orca.order.config.ConfigReader;
import com.orca.order.config.Locators;
import com.orca.order.pages.BuyOrderPage;
import com.orca.order.pages.LoginPage;
import com.orca.order.pages.SellOrderPage;

public class LoginTest extends BaseTest {

	@Test(priority = 1)

	public void verifylogin() {

		LoginPage login = new LoginPage();
		login.openLogin();
		login.openInvestorMode();
		login.enterMobile();
		login.ContinueBtn();
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter OTP: ");
		String otp = scan.nextLine();
		login.EnterOTP(otp);
		login.VerifyOtp();
		login.EnterTpin();
		login.SecureLogin();
		login.riskClosure();
		Assert.assertTrue(login.isSucessfull(),"Login failed: User not navigated to dashboard");

	}

	@Test(dependsOnMethods="verifylogin()")

	public void Buyorder() {
		BuyOrderPage buy = new BuyOrderPage();
		buy.orders();
		buy.ETFs();
		buy.clickBuy(ConfigReader.getProperty("etfname"));
		for (int i = 0; i < Integer.parseInt((ConfigReader.getProperty("quantity_increase"))); i++) {
			buy.IncQuants();
		}
		for (int i = 0; i < Integer.parseInt((ConfigReader.getProperty("price_increase"))); i++) {
			buy.IncPrice();
		}
		buy.BuyButton();
	}

	@Test(dependsOnMethods="verifylogin()")

	public void Sellorder() {
		SellOrderPage sell = new SellOrderPage();
		sell.orders();
		sell.Bonds_Market();
		sell.Govt_Securities();
		sell.Bondname(ConfigReader.getProperty("bondname"));
		sell.BondSell();
		sell.sellButton();
		sell.closeModal();
		String title = sell.getToastTitle();
		String message = sell.getToastMessage();

		System.out.println("Toast Title: " + title);
		System.out.println("Toast Message: " + message);

		Assert.assertEquals(title, "REJECTED");
		Assert.assertTrue(message.contains("Reason:"));
		Assert.assertTrue(message.contains("727GS2026"));
	}

}

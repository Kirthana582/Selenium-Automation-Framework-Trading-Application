package com.orca.order.config;

import org.openqa.selenium.By;

public class Locators {
	// investor mode

	public static By investor_mode = By
			.xpath("(//i[@class=\"fi fi-rr-arrow-small-right d-flex text-white fw-semibold\"])[1]");

	// Login page
	public static By mobilenumber = By.xpath("//input[contains(@id,\"inpuserid\")]");
	public static By continue_button = By.xpath("//button[@type='submit']");
	public static By OTP = By.xpath("//input[contains(@id,\"otp_box\")]");
	public static By verifyOTP = By.xpath("//button[contains(@type,\"submit\")]");
	public static By TPIN = By.xpath("//input[contains(@placeholder,\"Enter 6-digit Tpin\")]");
	public static By secure_login = By.xpath("//button[contains(@type,\"submit\")]");

	// risk closure
	public static By risk_Closure = By.xpath("//button[text()='I Understand']");

	// search page
	public static By orders = By.xpath("//a[@class='nav-link menumd']");
	public static By ETFS = By.xpath("//button[text()='ETFs']");
	public static By bonds = By.xpath("//button[text()='Bonds - Market']");
	public static By IPO = By.xpath("//button[text()='IPO']");
	public static By Basket = By.xpath("//button[text()='Basket']");

	// choose exchange
	public static By exchange = By.xpath("//input[@id='switcher-4']");

	// Dynamic locators
// find the ETF row
	public static By etfRow(String etfname) {
		return By.xpath("//tr[td[@data-label='ETF Name' and normalize-space()='" + etfname + "']]");
	}

// click BUY for that ETF
	public static By etfBuy(String etfname) {
		return By.xpath("//tr[td[@data-label='ETF Name' and normalize-space()='" + etfname
				+ "']]//button[normalize-space()='BUY']");
	}

	// sell etf
	public static By etfSell(String etfnames) {
		return By.xpath(
				"//tr[td[@data-label='ETF Name' and normalize-space()='etfnames']]//button[normalize-space()='SELL']");
	}

	// Quantity
	public static By increase_quants = By.xpath("//i[@class='fi fi-rr-plus d-flex inc ng-tns-c2777995507-0']");
	public static By decrease_quants = By.xpath("//i[@class='fi fi-rr-minus d-flex dec ng-tns-c2777995507-0']");

	// price
	public static By inc_price = By
			.xpath("//i[@class='fi fi-rr-plus d-flex inc ng-tns-c2777995507-0 ng-star-inserted']");
	public static By dec_price = By
			.xpath("//i[@class='fi fi-rr-minus d-flex dec ng-tns-c2777995507-0 ng-star-inserted']");

	public static By Buy_button=By.xpath("//button[@class='f-13 active ng-tns-c2777995507-0 buytab ng-star-inserted']");
	
	//Bonds_Market
	
	public static By bond=By.xpath("//button[@id='bondMarket-tab']");
	public static By govt_sec=By.xpath("//button[@id='gov-tab']");
	public static By bondName(String name) {
	    return By.xpath("//td[@data-label='Name' and normalize-space()='" + name + "']");
	}

	public static By bondSell= By.xpath("//ngb-modal-window[contains(@class,'show')]//button[contains(@class,'btn-sell') and normalize-space()='SELL']");
	public static By active_market_modal =
		    By.xpath("//div[@id='MarketwatchModal' and contains(@class,'show')]");
	public static By sell_button=By.xpath("//button[contains(@class,'selltab') and normalize-space()='Sell']");
	public static By modal_close =
		    By.xpath("//ngb-modal-window[contains(@class,'show')]//button[@type='button' and normalize-space()='Close']");
	public static By toast_title =
		    By.xpath("//div[@class='toast-title']");
	public static By toast_message =
		    By.xpath("//div[@class='toast-message']");

}

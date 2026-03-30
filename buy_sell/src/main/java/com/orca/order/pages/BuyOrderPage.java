package com.orca.order.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orca.order.config.ConfigReader;
import com.orca.order.config.Locators;
import com.orca.order.utils.DriverFactory;

public class BuyOrderPage {
	WebDriver driver;

	public BuyOrderPage() {
		driver = DriverFactory.getDriver();
	}

	public void orders() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.orders));
		driver.findElement(Locators.orders).click();
	}

	// ETFs.............

	public void ETFs() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.ETFS));
		driver.findElement(Locators.ETFS).click();
	}

	public void clickBuy(String etfname) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.etfBuy(etfname)));
		driver.findElement(Locators.etfBuy(etfname)).click();
	}

	public void IncQuants() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.increase_quants));
		driver.findElement(Locators.increase_quants).click();
	}

	public void DecQuants() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.decrease_quants));
		driver.findElement(Locators.decrease_quants).click();
	}

	public void IncPrice() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.inc_price));
		driver.findElement(Locators.inc_price).click();
	}

	public void DecPrice() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.dec_price));
		driver.findElement(Locators.dec_price).click();
	}

	public void BuyButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.Buy_button));
		driver.findElement(Locators.Buy_button).click();
	}

	// Bonds - Market..............

}

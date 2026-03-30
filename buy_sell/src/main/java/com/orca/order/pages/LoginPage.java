package com.orca.order.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orca.order.config.ConfigReader;
import com.orca.order.config.Locators;
import com.orca.order.utils.DriverFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage() {
		driver = DriverFactory.getDriver();
	}

	public void openLogin() {
		driver.get(ConfigReader.getProperty("baseURL"));
	}

	public void openInvestorMode() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.investor_mode));
		driver.findElement(Locators.investor_mode).click();
	}

	public void enterMobile() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.mobilenumber));
		driver.findElement(Locators.mobilenumber).sendKeys(ConfigReader.getProperty("mobilenumber"));
	}

	public void ContinueBtn() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.continue_button));
		driver.findElement(Locators.continue_button).click();
	}

	public void EnterOTP(String otp) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.OTP));
		driver.findElement(Locators.OTP).sendKeys(otp);
	}

	public void VerifyOtp() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.verifyOTP));
		driver.findElement(Locators.verifyOTP).click();
	}

	public void EnterTpin() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.TPIN));
		driver.findElement(Locators.TPIN).sendKeys(ConfigReader.getProperty("Tpin"));
	}

	public void SecureLogin() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.secure_login));
		driver.findElement(Locators.secure_login).click();
	}

	public void riskClosure() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(Locators.risk_Closure));
		driver.findElement(Locators.risk_Closure).click();
	}
	
	public boolean isSucessfull() {
		return driver.getCurrentUrl().contains("dashboard");
	}

}

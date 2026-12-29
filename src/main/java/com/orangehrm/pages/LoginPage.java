package com.orangehrm.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	WebDriver driver;

	@FindBy(name="username") WebElement uname;

	@FindBy(name="password") WebElement pwd;
	
	@FindBy(xpath="//button[normalize-space()='Login']") WebElement loginButton;
	@FindBy(className = "orangehrm-login-forgot-header")
	WebElement forgotPassword;
	


	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterUsername(String username) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOf(uname))
	        .sendKeys(username);
		
	}
	
	public void enterPassword(String pword) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(pwd)).sendKeys(pword);
	}

	
	public void clickLogin() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOf(loginButton)).click();;


	}
	
	By errmsg = By.xpath("//p[contains(@class, 'oxd-alert-content-text')]");
	public boolean isInvalidCredDisplayed()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(errmsg)).isDisplayed();
	}
	
	
	public int requiredCount()
	{
	    return driver.findElements(
	            By.xpath("//span[text()='Required']")
	        ).size();
	}
	
	public int getUsernameReqCount() {
	    return driver.findElements(
	        By.xpath("//input[@name='username']/ancestor::div[contains(@class,'oxd-input-group')]//span[text()='Required']")
	    ).size();
	}
	
	public int getPwdReqCount() {
	    return driver.findElements(
	        By.xpath("//input[@name='password']/ancestor::div[contains(@class,'oxd-input-group')]//span[text()='Required']")
	    ).size();
	}
	
	public String getPwdFieldType() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    return wait.until(
	        ExpectedConditions.visibilityOf(pwd)
	    ).getAttribute("type");
	}
	
	
	
	public boolean isLoginButtonEnabled() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOf(loginButton));
	    return loginButton.isEnabled();

	  
	}
	
	public void forGotPwd() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(forgotPassword)).click();
	}
	


}

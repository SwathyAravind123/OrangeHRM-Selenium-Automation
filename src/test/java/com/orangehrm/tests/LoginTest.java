package com.orangehrm.tests;

import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashBoardPage;
import com.orangehrm.pages.LoginPage;

public class LoginTest extends BaseTest{
	@Test(priority=1)
	public void verifyLogin()  {
		LoginPage logpage = new LoginPage(driver);
	    System.out.println("Current URL: " + driver.getCurrentUrl());
	    System.out.println("Page Title: " + driver.getTitle());
		logpage.enterUsername("Admin");
		logpage.enterPassword("admin123");
		logpage.clickLogin();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
		wait.until(ExpectedConditions.urlContains("dashboard"));
		System.out.println("After Login URL: " + driver.getCurrentUrl());
		DashBoardPage dpage =new DashBoardPage(driver);
		Assert.assertTrue(dpage.isDashBoardDispalyed(), "DashBoard is not dispalyed");
		
	}
	
	@Test(priority=2)
	public void verifyInvalidLogin() {
		LoginPage log = new LoginPage(driver);
		log.enterUsername("Admin");
		log.enterPassword("123");
		log.clickLogin();
		Assert.assertTrue(log.isInvalidCredDisplayed(), "Invalid credentials message is not displayed");
		
	}
	
	@Test(priority=3)
	public void verifyEmptyLogin() {
		LoginPage lg=new LoginPage(driver);
		lg.clickLogin();
		Assert.assertEquals(lg.requiredCount(), 2);
		
	}
	
	@Test(priority=4)
	public void verifyEmptyUserNameLogin() {
		LoginPage lg=new LoginPage(driver);
		lg.enterPassword("Admin123");
		lg.clickLogin();
		Assert.assertEquals(lg.getUsernameReqCount(), 1, "Username Required message is not displayed");
		
	}
	
	@Test(priority=5)
	public void verifyEmptyPwdLogin() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.clickLogin();
		Assert.assertEquals(lg.getPwdReqCount(), 1, "Password Required message is not displayed");
		
	}
	
	@Test(priority=6)
	public void verifyPwdIsMasked() {
		LoginPage lg=new LoginPage(driver);
		Assert.assertEquals(lg.getPwdFieldType(), "password", "Password field is not masked");
		
	}
	
	@Test(priority=7)
	public void verifyLoginBtnIsEnabled() {
		LoginPage lg=new LoginPage(driver);
		Assert.assertTrue(lg.isLoginButtonEnabled(), "Login Btn is not enaled");
		
	}
	
	@Test(priority=8)
	public void verifyForgotPwd() {
		LoginPage lg=new LoginPage(driver);
		lg.forGotPwd();
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("requestPasswordResetCode"));
		Assert.assertTrue(driver.getCurrentUrl().contains("requestPasswordResetCode"),"Forgot paswd page is not displayed");
		
	}
	
	
	
	


}

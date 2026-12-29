package com.orangehrm.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashBoardPage;
import com.orangehrm.pages.LoginPage;

public class DashBoardTest extends BaseTest{
	
	@Test(priority=1)
	public void verifyDashBoardUrl() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.enterPassword("admin123");
		lg.clickLogin();
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("dashboard"));
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),"Dashboard is not displayed");
		
	}
	
	@Test(priority=2)
	public void verifyDashboardHeading() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.enterPassword("admin123");
		lg.clickLogin();
		DashBoardPage dp=new DashBoardPage(driver);
		
		Assert.assertTrue(dp.isDashBoardDispalyed(),"Dashboard is not displayed");
		
	}
	
	@Test(priority=3)
	public void verifyAdminPage() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.enterPassword("admin123");
		lg.clickLogin();
		DashBoardPage dp=new DashBoardPage(driver);
		dp.clickAdminMenu();
		
		Assert.assertTrue(dp.isAdminPageDisplayed(),"Admin page is not displayed");
		
	}
	
	@Test(priority=4)
	public void verifyPimPage() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.enterPassword("admin123");
		lg.clickLogin();
		DashBoardPage dp=new DashBoardPage(driver);
		dp.clickPimMenu();
		
		Assert.assertTrue(dp.isPimPageDisplayed(),"Pim page is not displayed");
		
	}
	
	@Test(priority=5)
	public void verifyLeavePage() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.enterPassword("admin123");
		lg.clickLogin();
		DashBoardPage dp=new DashBoardPage(driver);
		dp.clickLeaveMenu();
		
		Assert.assertTrue(dp.isLeavePageDisplayed(),"Leave page is not displayed");
		
	}
	
	@Test(priority=6)
	public void verifyTimePage() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.enterPassword("admin123");
		lg.clickLogin();
		DashBoardPage dp=new DashBoardPage(driver);
		Assert.assertTrue(dp.isDashBoardDispalyed(), "Dashboard is not displayed");
		dp.clickTimeMenu();
		
		Assert.assertTrue(dp.isTimePageDisplayed(),"Time page is not displayed");
		
	}
	
	@Test(priority=7)
	public void verifyUserMgmt() {
		LoginPage lg=new LoginPage(driver);
		lg.enterUsername("Admin");
		lg.enterPassword("admin123");
		lg.clickLogin();
		DashBoardPage dp=new DashBoardPage(driver);
		dp.isDashBoardDispalyed(); 
		dp.clickAdminMenu();
		dp.clickUserMgmt();
		Assert.assertTrue(dp.isUsersSubmenuDisplayed(), "User Management submenu is not displayed");
		dp.clickUsers();
		Assert.assertTrue(driver.getCurrentUrl().contains("viewSystemUsers"),"Users page is not displayed");

		dp.clickAdd();
		Assert.assertTrue(driver.getCurrentUrl().contains("saveSystemUser"), "Add user page is not displayed");
		dp.clickuserRole();
		dp.selectAdminRole();
		dp.enterEmpName("Swathy");
		dp.clickStatus();
		dp.selectStatus(1); // Enabled
		System.out.println("Selected Status: " + dp.getStatus());
		dp.enterUsername("SwathyNiv@123");
		dp.enterPwd("Test@12345");
		dp.enterConfirmPassword("Test@12345");
		dp.clickSave();
		
		
	}
	

	

}

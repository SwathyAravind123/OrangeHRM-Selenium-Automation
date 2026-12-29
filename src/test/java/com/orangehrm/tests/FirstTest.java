package com.orangehrm.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {
	
	@Test
	public void launchBrowser() {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		String title = driver.getTitle();
		//System.out.println(title);
        Assert.assertEquals(title, "OrangeHRM");
		driver.quit();
		
	}
	
	

}

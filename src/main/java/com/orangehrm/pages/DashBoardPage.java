package com.orangehrm.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashBoardPage {
	WebDriver driver;
    By dashboardHeading = By.xpath("//h6[normalize-space()='Dashboard']");
    By adminMenu = By.cssSelector("a[href='/web/index.php/admin/viewAdminModule']");
    By pimMenu = By.cssSelector("a[href='/web/index.php/pim/viewPimModule']");
    By leaveMenu = By.cssSelector("a[href='/web/index.php/leave/viewLeaveModule']");
    By timeMenu = By.cssSelector("a[href='/web/index.php/time/viewTimeModule']");

	
	public DashBoardPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	
	public boolean isDashBoardDispalyed()
	{
		 WebDriverWait wait =
			        new WebDriverWait(driver, Duration.ofSeconds(15));

			    return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeading)
			    ).isDisplayed();
	}
	
	public void clickAdminMenu() {

	    WebDriverWait wait =
	        new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(
	        ExpectedConditions.elementToBeClickable(adminMenu)
	    ).click();
	}
	
	public boolean isAdminPageDisplayed()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.urlContains("admin/viewSystemUsers"));
	}
	
	//pim
	public void clickPimMenu() {

	    WebDriverWait wait =
	        new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(
	        ExpectedConditions.elementToBeClickable(pimMenu)
	    ).click();
	}
	
	
	public boolean isPimPageDisplayed()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.urlContains("pim/viewEmployeeList"));
	}
	
	//leave
	
	public void clickLeaveMenu() {

	    WebDriverWait wait =
	        new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(
	        ExpectedConditions.elementToBeClickable(leaveMenu)
	    ).click();
	}
	
	
	public boolean isLeavePageDisplayed()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.urlContains("leave/viewLeaveList"));
	}
	
	//time
	
	public void clickTimeMenu() {

	    WebDriverWait wait =
	        new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(
	        ExpectedConditions.elementToBeClickable(timeMenu)
	    ).click();
	}
	
	
	public boolean isTimePageDisplayed()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.urlContains("time/viewEmployeeTimesheet"));
	}
	
	//usermgmnt
	
	@FindBy(xpath="//span[normalize-space()='User Management']") WebElement userManagement;
	@FindBy(xpath="//a[normalize-space()='Users']") WebElement users;
	@FindBy(xpath="//button[normalize-space()='Add']") WebElement add;
	
	public void clickUserMgmt() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(userManagement)).click();
		
	}
	
	public boolean isUsersSubmenuDisplayed() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOf(users)).isDisplayed();
	}
	
	public void clickUsers() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.elementToBeClickable(users)).click();
	
	}
	
	public void clickAdd() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.elementToBeClickable(add)).click();
	
	}
	@FindBy(xpath="//label[normalize-space()='User Role']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]")
	WebElement userRole;
	@FindBy(xpath="//div[@role='option' and normalize-space()='Admin']")
	WebElement adminOption;
	@FindBy(xpath="//input[@placeholder='Type for hints...']") WebElement employeeName;
	@FindBy(xpath="//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/form[@class='oxd-form']/div[@class='oxd-form-row']/div[@class='oxd-grid-2 orangehrm-full-width-grid']/div[3]/div[1]/div[2]/div[1]") 
	WebElement status;
	
	public void clickuserRole() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(userRole)).click();
	}
	
	public void selectAdminRole() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(adminOption)).click();
	}
	
	public void enterEmpName(String name)
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(employeeName)).sendKeys(name);
	}
	
	public void clickStatus() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(status)).click();
	}
	
	@FindBy(className = "oxd-select-option")
	List<WebElement> statusOptions;
	
	public void selectStatus(int index) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfAllElements(statusOptions));
	    statusOptions.get(index).click();
	}
	
	public String getStatus() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    return wait.until(ExpectedConditions.visibilityOf(status)).getText();
	}
	
	
	@FindBy(xpath="//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	WebElement username;
	
	public void enterUsername(String uname) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(username)).sendKeys(uname);
	}
	
	@FindBy(xpath="//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	WebElement password;
	
	public void enterPwd(String pwd) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(pwd);
	}
	
	@FindBy(xpath="//label[normalize-space()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	WebElement confirmPassword;
	
	public void enterConfirmPassword(String cpwd) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(confirmPassword)).sendKeys(cpwd);
	}
	
	@FindBy(xpath="//button[normalize-space()='Save']") 
	WebElement save;
	
	public void clickSave() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(save)).click();
	}
	
		
	}
	
	


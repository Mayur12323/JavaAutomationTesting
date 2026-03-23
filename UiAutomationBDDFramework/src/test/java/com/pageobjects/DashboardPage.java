package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

	public WebDriver ldriver;

	public DashboardPage(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	//Find the WebElements
	@FindBy(xpath="(//div[@class='oxd-grid-3 orangehrm-quick-launch']/div/button)[1]") 
	WebElement assignLeaveLink;

	@FindBy(xpath="(//div[@class='oxd-grid-3 orangehrm-quick-launch']/div/button)[2]")
	WebElement leaveListLink ;
	
	@FindBy(xpath="(//div[@class='oxd-grid-3 orangehrm-quick-launch']/div/button)[3]")
	WebElement timesheetLink ;
	
	//
	@FindBy(xpath="//h6[text()='Assign Leave']")  
	WebElement assignLeaveText ;
	
	@FindBy(xpath="//h5[text()='Leave List']")
	WebElement leaveListText ;
	
	@FindBy(xpath="//h6[text()='Select Employee']")
	WebElement selectEmployeeText ;
	
	@FindBy(xpath="//p[text()='Time at Work']")
	WebElement timeWorkSectionText ;
	
	@FindBy(xpath="//p[text()='My Actions']")
	WebElement myActionsSectionText ;
	
	@FindBy(xpath="//p[text()='Quick Launch']")
	WebElement quickLaunchSectionText ;
	
	//Actions on Dashboard page
	public void clickAssignLeave() throws Exception
	{
		assignLeaveLink.click();
		Thread.sleep(2000);
	}
	
	public void clickLeaveListLink() throws Exception
	{
		leaveListLink.click();
		Thread.sleep(2000);
	}
	
	public void clickTimesheetLink() throws Exception
	{
		timesheetLink.click();
		Thread.sleep(2000);
	}
	
	
	public boolean presenceOfAssignLeaveText()
	{
		return assignLeaveText.isDisplayed();
	}
	
	public boolean presenceOfLeaveListText()
	{
		return leaveListText.isDisplayed();
	}
	
	public boolean presenceOfSelectEmployeeText()
	{
		return selectEmployeeText.isDisplayed();
	}
	
	
	public boolean presenceOfTimeWorkSection() 
	{
		return timeWorkSectionText.isDisplayed();
	}

	public boolean presenceOfMyActionsSection()
	{
		return myActionsSectionText.isDisplayed();
	}
	
	public boolean presenceOfQuickLaunchSection()
	{
		return quickLaunchSectionText.isDisplayed();
	}
	
}

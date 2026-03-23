package com.stepdefinition;

import java.io.File;

import java.io.IOException;
import java.util.Date;

import org.apache.logging.log4j.LogManager;	
import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.base.BaseClass;
import com.pageobjects.DashboardPage;
import com.pageobjects.LoginPage;
import com.utils.ReadConfig;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Stepdefinition extends BaseClass {

	@Before()
	public void setUp()
	{
		System.out.println("Set Up Method/ Before Scenario hook Executed.....");
		//WebDriverManager.chromedriver().setup();
		//driver=new ChromeDriver();
		config = new ReadConfig();
		log = LogManager.getLogger("Stepdefinition");

		String browserValue = config.getBrowser();

		switch(browserValue.toLowerCase())
		{
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
			driver.manage().window().maximize();
			break;

		case "edge":
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			driver.manage().window().maximize();
			break;

		default:
			driver = null;
			break;
		}
	}

	@Given("User Launches the browser")
	public void user_launches_the_browser() {

		loginPg=new LoginPage(driver);
		dashPg= new DashboardPage(driver);
		log.warn("Browser is launched !!!");
	}

	@When("User opens URL {string}")
	public void user_opens_url(String url) throws Exception {
		String testUrl = config.getUrl();
		driver.get(testUrl);
		log.info("URL is Opened !!!");
		Thread.sleep(5000);
	}

	@When("User enters user id as {string}")
	public void user_enters_user_id_as(String uname) {
		String testUser = config.getUser();
		loginPg.enterUser(testUser);
		log.info("Username  is Entered !!!");

	}

	@When("User enters password as {string}")
	public void user_enters_password_as(String pass) {
		String testPassword = config.getPassword();
		loginPg.enterPassword(testPassword);
		log.info("Password  is Entered !!!");
	}

	@When("Clicks on Login button")
	public void clicks_on_login_button() throws Exception {
		loginPg.clickLogin();
		log.info("Login button is Clicked !!!");
		Thread.sleep(8000);
	}

	@Then("Page Title should be {string}")
	public void page_title_should_be(String expectedTitle) {
		String actualTitle = driver.getTitle();

		if(actualTitle.equals(expectedTitle))
		{
			Assert.assertTrue(true);
			log.info("Title is matched !!!");
		}
		else
		{
			Assert.assertTrue(false);
			log.error("Title is mis-matched !!!");
		}

	}

	@Then("close browser")
	public void close_browser() throws Exception {
		driver.close();
		log.info("Browser is Closed !!!");
		Thread.sleep(3000);
	}

	//Steps for Dashboard///////////////////////////////////////////////////////////////////////////////

	@Then("User clicks on Assign Leave link")
	public void user_clicks_on_assign_leave_link() throws Exception {
		dashPg.clickAssignLeave();
		log.info("Assign Leave link is Clicked !!!");
		Thread.sleep(2000);
	}

	@Then("User navigates back to dashboard")
	public void user_navigates_back_to_dashboard() throws Exception {
		driver.navigate().back();
		log.info("Naviagted back to Dashboard !!!");
		Thread.sleep(2000);
	}

	@Then("User clicks on Leave list link")
	public void user_clicks_on_leave_list_link() throws Exception {
		dashPg.clickLeaveListLink();
		log.info("Leave List link is Clicked !!!");
		Thread.sleep(2000);
	}

	@Then("User clicks on timesheet link")
	public void user_clicks_on_timesheet_link() throws Exception {
		dashPg.clickTimesheetLink();
		log.info("Timesheet link is Clicked !!!");
		Thread.sleep(2000);
	}

	@Then("Validates the Assign Leave section")
	public void validates_the_assign_leave_section() {
		Assert.assertTrue(dashPg.presenceOfAssignLeaveText());
		log.info("Assign Leave section is Validated !!!");
	}

	@Then("Validates the Leave List section")
	public void validates_the_leave_list_section() {
		Assert.assertTrue(dashPg.presenceOfLeaveListText());
		log.info("Assign Leave List section is Validated !!!");
	}

	@Then("Validates the Select Employee section")
	public void validates_the_select_employee_section() {
		Assert.assertTrue(dashPg.presenceOfSelectEmployeeText());
		log.info("Timesheet section is Validated !!!");
	}

	@Then("User verifies the presence of Time at work section")
	public void user_verifies_the_presence_of_time_at_work_section() {
		Assert.assertTrue(dashPg.presenceOfTimeWorkSection());
	}

	@Then("User verifies the presence of My Actions section")
	public void user_verifies_the_presence_of_my_actions_section() {
		Assert.assertTrue(dashPg.presenceOfMyActionsSection());
	}

	@Then("User verifies the presence of Quick Launch section")
	public void user_verifies_the_presence_of_quick_launch_section() {
		Assert.assertTrue(dashPg.presenceOfQuickLaunchSection());
	}

	/*
	@After   //hook
	public void tearDown(Scenario sc) throws Exception
	{
		System.out.println("Tear Down Method/ After Scenario hook Executed.....");

		if(sc.isFailed())
		{
			Date currentDate = new Date();
			System.out.println("The date is : "+ currentDate);
			String updatedDate = currentDate.toString().replace(" ", "-").replace(":", "-");
			System.out.println("The date is : "+ updatedDate); 

			TakesScreenshot ts = (TakesScreenshot)driver ;
			File sourceFile =ts.getScreenshotAs(OutputType.FILE);
			File destinationFile = new File(".//AllScreenshots//AppScreenshot "+updatedDate+".png");                                                                       
			FileUtils.copyFile(sourceFile, destinationFile);
		}

		driver.quit();
	}
	 */

	@AfterStep
	public void addScreenshot(Scenario sc)
	{
		if(sc.isFailed())
		{
			TakesScreenshot ts = (TakesScreenshot)driver ;
			byte[] screenShot = ts.getScreenshotAs(OutputType.BYTES);
			sc.attach(screenShot, "image/png", sc.getName());
		}

	}

}
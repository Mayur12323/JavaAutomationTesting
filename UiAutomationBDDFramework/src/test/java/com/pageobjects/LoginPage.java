package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public WebDriver ldriver;

	public LoginPage(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	@FindBy(name="username")
	WebElement userNameField;

	@FindBy(name="password")
	WebElement passwordField;

	@FindBy(xpath="//button[@type='submit']")
	WebElement loginButton;

	public void enterUser(String usr)
	{
		userNameField.clear();
		userNameField.sendKeys(usr);
	}

	public void enterPassword(String pwd)
	{
		passwordField.clear();
		passwordField.sendKeys(pwd);
	}

	public void clickLogin()
	{
		loginButton.click();
	}

}

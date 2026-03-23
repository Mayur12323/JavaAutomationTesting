package com.base;

import org.apache.logging.log4j.*;
import org.openqa.selenium.WebDriver;

import com.pageobjects.DashboardPage;
import com.pageobjects.LoginPage;
import com.utils.ReadConfig;

public class BaseClass {

	public  WebDriver driver;
	public LoginPage loginPg;
	public DashboardPage dashPg;
	
	public ReadConfig config;
	public Logger log;
	
}

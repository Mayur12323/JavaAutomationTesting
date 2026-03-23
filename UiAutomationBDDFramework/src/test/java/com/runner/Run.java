package com.runner;

import org.junit.runner.RunWith;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;


//@RunWith(Cucumber.class)
@CucumberOptions (
		features= {".//Features/Login.feature", ".//Features/Dashboard.feature"},
		glue = "com.stepdefinition",
		dryRun = false,
		monochrome = true,
		tags="@regression",
		plugin = {"pretty","html:target/report/Execution_Report.html"}
		//plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"} 
		
		)

public class Run extends AbstractTestNGCucumberTests  {
//this needs to be kept empty
}

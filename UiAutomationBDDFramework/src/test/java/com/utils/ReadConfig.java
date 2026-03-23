package com.utils;

import java.io.FileInputStream;
import java.util.Properties;

import com.base.BaseClass;

public class ReadConfig extends BaseClass {
	
	Properties properties;
	String path = "config.properties";
	
	//constructor to initialize
	public ReadConfig()
	{
		try
		{
			properties = new Properties();
			FileInputStream fis = new FileInputStream(path);
			properties.load(fis);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	//reading the values from config. properties file
	public String getBrowser()
	{
		String value = properties.getProperty("browser");
		
		if(value !=null)
		{
			return value;
		}
		else
		{
			throw new RuntimeException("Browser value not specified !!");
		}
	}
	
	public String getUrl()
	{
		String value = properties.getProperty("enterurl");
		
		if(value !=null)
		{
			return value;
		}
		else
		{
			throw new RuntimeException("Browser value not specified !!");
		}
	}
	
	public String getUser()
	{
		String value = properties.getProperty("enteruser");
		
		if(value !=null)
		{
			return value;
		}
		else
		{
			throw new RuntimeException("Browser value not specified !!");
		}
	}
	
	public String getPassword()
	{
		String value = properties.getProperty("enterpassword");
		
		if(value !=null)
		{
			return value;
		}
		else
		{
			throw new RuntimeException("Browser value not specified !!");
		}
	}
	
}

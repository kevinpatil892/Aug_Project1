package com.project.utilitypackage;

import java.util.Date;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Utility_class 
{
	public WebDriver driver;
	
	public static void SS_method(WebDriver driver) throws IOException
	{
		Date date= new Date();
		DateFormat d= new SimpleDateFormat("dd-MM-yy & HH-mm-ss");
		String newDate = d.format(date);
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		File source= ts.getScreenshotAs(OutputType.FILE);
		File Dest= new File("C:\\Users\\admin\\Desktop\\July_Automation\\Aug SS\\image" + newDate + ".jpg");
		FileHandler.copy(source, Dest);
	}

	public static void scrollmethod(WebDriver driver)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000");
		
	}
}

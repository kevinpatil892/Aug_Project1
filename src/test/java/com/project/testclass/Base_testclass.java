package com.project.testclass;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import com.project.pomclass.Home_Page;
import com.project.pomclass.Login_Page;


@Listeners(com.project.utilitypackage.Listener_class.class)

public class Base_testclass
{
	public WebDriver driver;
	public Logger log;
//	@Parameters("browsername")
	                                                                                                                                                                                                                                              
	@BeforeClass
	public void setup_method()
	{
		log= LogManager.getLogger(Base_testclass.class);
				
//		if(browsername.equals("chrome"))
//		{
//			driver= new ChromeDriver();
//		}
//		else if(browsername.equals("firefox"))
//		{
//			driver= new FirefoxDriver();
//		}
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		log.info("Browser opened");
		driver.get("https://www.saucedemo.com/");
		log.info("URL opened");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
	}
	
	@BeforeMethod
	public void setupmethod()
	{
		Login_Page lp= new Login_Page(driver);
		lp.usermethod();
		lp.passmethod();
		lp.loginmethod();
		log.info("user Loged in successfully");
	}
	
	@AfterMethod
	public void teardownmethod()
	{
		Home_Page hp=new Home_Page(driver);
		hp.menumethod();
		hp.logoutmethod();
		log.info("user Loged out successfully");
	}
	
	@AfterClass
	public void tear_method()
	{
		driver.quit();
		log.info("Browser closed");
	}

}

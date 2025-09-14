package com.project.testclass;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.project.pomclass.Home_Page;

public class TC02_aboutfunctionality extends Base_testclass
{
	@Test
	public void aboutmethod()
	{
		Home_Page hp= new Home_Page(driver);
		hp.menumethod();
		hp.aboutmethod();
		log.info("moved to about page");
		
		String aboutacturl=driver.getCurrentUrl();
		String aboutexpurl="https://saucelabs.com/";
		Assert.assertEquals(aboutacturl, aboutexpurl);
		
		driver.navigate().back();
		log.info("moved to home page");
	}

}

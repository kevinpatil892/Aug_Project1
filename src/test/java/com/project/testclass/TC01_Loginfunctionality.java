package com.project.testclass;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.project.utilitypackage.Utility_class;

public class TC01_Loginfunctionality extends Base_testclass
{
	@Test
	public void loginmethod() throws IOException
	{
		
		String acturl="https://www.saucedemo.com/inventory.html";
		String expurl=driver.getCurrentUrl();
		Assert.assertEquals(acturl, expurl);
		Utility_class.SS_method(driver);
		
	
	}
}

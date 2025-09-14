package com.project.testclass;

import org.testng.annotations.Test;

import com.project.pomclass.Home_Page;

public class TC04_filteritem extends Base_testclass
{
	@Test
	public void filtermethod() throws InterruptedException
	{
		Home_Page hp= new Home_Page(driver);
		hp.filtermethod();
		hp.lowtohigh_method();
		
		
	}

}

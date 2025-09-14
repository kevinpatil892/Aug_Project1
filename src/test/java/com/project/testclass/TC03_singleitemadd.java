package com.project.testclass;

import java.io.IOException;

import org.testng.annotations.Test;

import com.project.pomclass.Home_Page;
import com.project.utilitypackage.Utility_class;

public class TC03_singleitemadd extends Base_testclass
{
	@Test
	public void singleitemmethod() throws IOException
	{
		Home_Page hp= new Home_Page(driver);
		hp.singleitemmethod();
		log.info("single itme added to cart");
		
		hp.checkremovetext();
		Utility_class.SS_method(driver);
	}

}

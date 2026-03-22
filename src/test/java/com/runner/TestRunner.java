package com.runner;

import org.manager.PageObjectManager;
import com.reusableMethod.BaseClass;

public class TestRunner extends BaseClass {
	
	public static void main(String[] args)  {
		browserLaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("browser"));
		urlLaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("blazeurl"));
		PageObjectManager.getPageObjectManager().getLoginPage().getloginPage();
		PageObjectManager.getPageObjectManager().getProductPage().getProductPage();
		PageObjectManager.getPageObjectManager().getCartPage().getCartPagePOM();
		//project done
	}
	
	
}

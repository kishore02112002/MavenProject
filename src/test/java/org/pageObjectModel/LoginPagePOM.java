package org.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElement.LoginPageElement;
import com.reusableMethod.BaseClass;
import com.utility.FileReaderManager;



public class LoginPagePOM extends BaseClass implements LoginPageElement  {   // 1.@findBy 2.constructor 3.actionMethod
	
	//driver.findEement(By.name(""));
	
	@FindBy(id=login_id)
	private  WebElement login;
	
	@FindBy(id = username_id)
	private  WebElement username;
	
	@FindBy(id = password_id)
	private WebElement password;
	
	@FindBy(xpath=loginbtn_xpath)
	private WebElement loginbtn;
	
	public LoginPagePOM() {
		
		PageFactory.initElements(driver, this);
		
	}
	
FileReaderManager reader = new FileReaderManager();
	
	public  void getloginPage() {
		implicitWait(10);
		elementClick(login);
		implicitWait(20);
		passValue(username,reader.getProperty("username"));
		passValue(password,reader.getProperty("password"));
		elementClick(loginbtn);
	    
		
	}
}
	
	

 
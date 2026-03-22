package org.pageObjectModel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElement.ProductPageElements;
import com.reusableMethod.BaseClass;

public class ProductPage extends BaseClass implements ProductPageElements{

	@FindBy(linkText=phones_linkText)
	private WebElement phones;
	
	@FindBy(xpath=galaxyS7_xpath)
	private WebElement galaxyS7;
	
	@FindBy(xpath=cartBtn_xpath)
	private WebElement cartBtn;
	
	
	public  ProductPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void getProductPage() {
		implicitWait(9);
		elementClick(phones);
		elementClick(galaxyS7);
		elementClick(cartBtn);
		alertHandle("ok");
	}
	
	
}

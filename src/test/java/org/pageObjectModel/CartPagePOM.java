package org.pageObjectModel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElement.CartPageElements;
import com.reusableMethod.BaseClass;

public class CartPagePOM extends BaseClass implements CartPageElements{

	@FindBy(id=cart_id)
	private WebElement cart;
	
	@FindBy(xpath=placeOrder_xpath)
	private WebElement placeOrder;
	
	@FindBy(id=name_id)
	private WebElement name;
	
	@FindBy(xpath=country_xpath)
	private WebElement country;
	
	@FindBy(xpath=city_xpath)
	private WebElement city;
	
	@FindBy(xpath=creditCard_xpath)
	private WebElement creditCard;
	
	@FindBy(xpath=month_xpath)
	private WebElement month;
	
	@FindBy(xpath=year_xpath)
	private WebElement year;
	
	@FindBy(xpath=purchase_xpath)
	private WebElement purchase;
	
	@FindBy(xpath=confirmation_xpath)
	private WebElement confirmation;
	
	@FindBy(xpath=completed_xpath)
	private WebElement completed;
	
	public CartPagePOM() {
		PageFactory.initElements(driver, this);
	}
	
	public void getCartPagePOM() {
		
		elementClick(cart);
		try {
			takeScreenshot("C:\\Users\\HP\\eclipse-workspace\\MavenProject\\snap\\img1.png");
		} catch (IOException e) {
		}
		elementClick(placeOrder);
		passValue(name,"kitcha");
		passValue(country, "india");
		passValue(city, "kerala");
		passValue(creditCard,"5649 2675 3099 6566" );
		passValue(month, "march");
		passValue(year, "2078");
		elementClick(purchase);
		try {
			takeScreenshot("C:\\Users\\HP\\eclipse-workspace\\MavenProject\\snap\\img2.png");
		} catch (IOException e) {
		}
		elementClick(completed);
	}
	
}

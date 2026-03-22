package org.manager;

import org.pageObjectModel.CartPagePOM;
import org.pageObjectModel.LoginPagePOM;
import org.pageObjectModel.ProductPage;

import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private static PageObjectManager manager;
	
	private  FileReaderManager reader;
	private  LoginPagePOM login;
	private  CartPagePOM cart;
	private  ProductPage product;
	
	
	
	private PageObjectManager() {
		
	}
	
	
	public static PageObjectManager getPageObjectManager() {
		if(manager==null) {
			manager = new PageObjectManager();
		}
		return manager;
	}
	public  FileReaderManager getFileReaderManager() {
		if(reader==null) {
			reader = new FileReaderManager();
		}
		return reader;
	}
	public  LoginPagePOM getLoginPage() {
		if(login==null) {
			login = new LoginPagePOM();
		}
		return login;
	}
	public  CartPagePOM getCartPage() {
		if(cart==null) {
			cart = new CartPagePOM();
		}
		return cart;
	}
	public  ProductPage getProductPage() {
		if(product==null) {
			product = new ProductPage();
		}
		return product;
	}

}

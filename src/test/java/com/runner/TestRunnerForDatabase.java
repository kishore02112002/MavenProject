package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.reusableMethod.BaseClass;
import com.utility.ReadExcelRead;


public class TestRunnerForDatabase extends BaseClass {
	
   public static void main(String[]args) throws Throwable {
	   
	   browserLaunch("chrome");
	   urlLaunch("https://www.youtube.com/");
	   
	   implicitWait(3);
	   
	   WebElement searchbar = driver.findElement(By.name("search_query"));
	   passValue(searchbar, ReadExcelRead.getParticularData(0, 0));
	   WebElement click = driver.findElement(By.className("ytSearchboxComponentSearchButton"));
	   elementClick(click);
	   staticWait(3000);
	   
	   takeScreenshot("C:\\Users\\HP\\eclipse-workspace\\MavenProject\\snap\\image.png");
	   
 	
	
	
	
}
}

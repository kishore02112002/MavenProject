package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager {
	
	private static Properties property;

	private static  void setUpProperty()  {
		
		File file=new File("C:\\Users\\HP\\eclipse-workspace\\MavenProject\\src\\main\\resources\\TestData.properties");	
		
		try {
			FileInputStream fs=new FileInputStream(file);
			
			 property = new Properties();
			property.load(fs);
		} catch (FileNotFoundException e) {
			
		} catch (IOException e) {
			
		}
		
	}
	
	public static String getProperty(String key) {
		
		setUpProperty();
		String value = property.getProperty(key);
	
		return value;
		
	}
	
	
	
}

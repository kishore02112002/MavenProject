package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.microsoft.schemas.office.visio.x2012.main.RowType;


public class  ReadExcelRead {
	public static String getParticularData(int rownum,int colnum){
		String data=null;
	try {
		File file=new File("C:\\Users\\HP\\Downloads\\Java.xlsx");
		
		Workbook book = new XSSFWorkbook(file);
		
		Sheet sheet = book.getSheet("Sheet1");
		    Row row = sheet.getRow(rownum);
		   Cell cell = row.getCell(colnum);
		   
		   data= cell.getStringCellValue();
		   
		   System.out.println(data);
	} catch (Exception e) {
		e.printStackTrace();
	}
	
	return data;
	}
	
	public static void  readAllData(){
		
		try {
			File file=new File("C:\\Users\\HP\\Downloads\\DataDriven_IPT.xlsx");
			
			Workbook book = new XSSFWorkbook(file);
			
			Sheet sheet = book.getSheet("Sheet1");
			
			int lastRowNum = sheet.getLastRowNum();
			System.out.println("row count"+lastRowNum);
			
			short lastCellNum = sheet.getRow(0).getLastCellNum();
			System.out.println("colum count"+lastCellNum);
			
		    for (int j = 0; j < lastRowNum; j++) {
				Row row = sheet.getRow(j);
				for (int i = 0; i <lastCellNum ; i++) {
					Cell cell = row.getCell(i);
					DataFormatter dataFormet=new DataFormatter();
					String formatCellValue = dataFormet.formatCellValue(cell);
					System.out.println(formatCellValue);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
       
	public static void main(String[]args) {
     	//readAllData();
		//getParticularData();
	}
	
}

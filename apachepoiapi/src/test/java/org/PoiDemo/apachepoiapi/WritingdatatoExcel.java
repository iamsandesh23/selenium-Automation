package org.PoiDemo.apachepoiapi;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingdatatoExcel {

	public static void main(String[] args) throws IOException {
		
		// TODO Auto-generated method stub
		
		 //FileOutputStream file = new FileOutputStream("/Users/apple/Desktop/JavaPractice/apachepoiapi/testfiles/myexcelfile.xlsx");
		 
		 XSSFWorkbook workbook = new XSSFWorkbook();
		 
		 XSSFSheet sheet = workbook.createSheet("TestData1");
		 
		  XSSFRow row1 = sheet.createRow(0);
		  
		  row1.createCell(0).setCellValue("Java");
		  row1.createCell(1).setCellValue(12);
		  row1.createCell(2).setCellValue('C');
		  row1.createCell(3).setCellValue(123.34);
		  
		  XSSFRow row2 = sheet.createRow(1);
		  
		  row2.createCell(0).setCellValue("Python");
		  row2.createCell(1).setCellValue(15);
		  row2.createCell(2).setCellValue('P');
		  row2.createCell(3).setCellValue(423.34);
		  
		  XSSFRow row3 = sheet.createRow(2);
		  
		  row3.createCell(0).setCellValue("Selenium");
		  row3.createCell(1).setCellValue(23);
		  row3.createCell(2).setCellValue('S');
		  row3.createCell(3).setCellValue(12356.34);
		  
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir") + "/myexcelfile.xlsx");
		
		workbook.write(file);
		
		workbook.close();
		file.close();

		  
		  


	}

}

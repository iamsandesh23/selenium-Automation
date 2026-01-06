package org.PoiDemo.apachepoiapi;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//FileInputStream	 file = new FileInputStream("/Users/apple/Desktop/JavaPractice/apachepoiapi/testfiles/testdata.xlsx");
		FileInputStream	 file = new FileInputStream(System.getProperty("user.dir") + "/testfiles/testdata.xlsx");
		
		 XSSFWorkbook workbook = new XSSFWorkbook(file);
		 
		 
		 XSSFSheet sheet = workbook.getSheet("Sheet1");
		 
		 int lastrow = sheet.getLastRowNum();
		 
		 
		  short totalcell = sheet.getRow(1).getLastCellNum();
		 
		 System.out.println(lastrow);
		 System.out.println(totalcell);
		 
		 for(int row = 0; row <=lastrow ; row ++) {
			 
			 
			  XSSFRow currentRow = sheet.getRow(row);
			 
			 for(int cells = 0; cells < totalcell ; cells ++ ) {
				 
				   XSSFCell cell = currentRow.getCell(cells);
				   System.out.print(cell+"\t");
				 
			 }
			 
			   System.out.println();
			 
		 }
		 
		 workbook.close();
		 file.close();
		 		 

	}

}

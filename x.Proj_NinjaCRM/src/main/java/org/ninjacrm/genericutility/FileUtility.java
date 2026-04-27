package org.ninjacrm.genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


/**
 * 
 */
public class FileUtility {
	
	/**
	 * 
	 * @param key
	 * @return
	 * @throws IOException
	 */

	public String ToLearn_ReadDataFromPropertiesFile(String key) throws IOException {
		
		//create object for FileInputS78ztream class
		
		FileInputStream fs = new FileInputStream("./src/test/resources/testdata.properties");
		
		//create object from properties file
		
		Properties pro = new Properties();
		
		//load the data into the script
		
		pro.load(fs);
		
		// fetch data from properties file using key
		
		String value = pro.getProperty(key);   
		
		return value;
		
		
	}
	/**
	 * 
	 * @param key
	 * @param j 
	 * @param i 
	 * @return
	 * @throws IOException
	 */
	
	
	
	public String readDataFromPropertiesFile(String key, int i, int j) throws IOException {
		
		//create object fileinputstream class
		FileInputStream fi = new FileInputStream("C://users//HP//eclipse-Workspace/");
		
		//create object properties file
		Properties pro = new Properties();
		
		//load the data into the script
		pro.load(fi);
		
		//fetch data from propeties file using key
		String value = pro.getProperty(key);
		
		//return value
		return value;
	}
		
		/**
		 * @throws IOException 
		 * @throws EncryptedDocumentException 
		 * 
		 */
		public String readDataFromExcelFile1(String SheetName, int RowNum, int CellNum) throws EncryptedDocumentException, IOException {
			
			//create object for FileInputStream class
			
			FileInputStream fis = new FileInputStream("./src/test/resource/testdata.xlsx");
			
			//open the excel 
			Workbook wb = WorkbookFactory.create(fis);
			
			//fetch data from Excel
			String value = wb.getSheet("sheet1").getRow(RowNum).getCell(CellNum).getStringCellValue();
			
			return value;
		}
		
		/**
		 * this method is used to read multiple data from excel file
		 * we can store it in object[][]
		 * @param SheetName
		 * @return
		 * @throws IOException 
		 * @throws EncryptedDocumentException 
 		 */
		public Object[][] readMultipleDataFromExcel(String SheetName) throws EncryptedDocumentException, IOException{
			
			FileInputStream fis = new FileInputStream("./src/test/resource/testdata.xlsx");
			
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sheet = wb.getSheet(SheetName);
			
			int lastrowcount = sheet.getLastRowNum();
			int lastcellcount = sheet.getRow(0).getLastCellNum();
			Object[][] objarr = new Object[lastrowcount][lastcellcount];
			for(int i = 1; i<= lastrowcount; i++) {
				Row row = sheet.getRow(1);
				
				for(int j = 0; j<= lastcellcount; j++) {
					
					objarr[i-1][j] = row.getCell(j).getStringCellValue();
					
				}
			
				}
			return objarr;
			
			
	
	}
	public String readDataFromPropertiesFile(String string) {
		// TODO Auto-generated method stub
		return null;
	}
	public String ReadDataFromPropertiesFile(String P) {
		// TODO Auto-generated method stub
		return null;
	}
	public String readDataFromExcelFile(String string, int i, int j) {
		// TODO Auto-generated method stub
		return null;
	}
	                                               
//	 public StringreadDataFromExcelFile() {
//		  
//		 //create object for fileinputstream class
//		 FileInputStream fi = new FileInputStream("");
//		 
//		 //load the data into the script
//		 
//	 }
}
  
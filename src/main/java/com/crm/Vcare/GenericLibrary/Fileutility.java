package com.crm.Vcare.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * this is generic class used to read data from property file.
 */
public class Fileutility {

	/**
	 * this method is used to read data from property file.
	 * 
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String Readdatafromprperty(String key) throws IOException {

		FileInputStream f = new FileInputStream(IpathConstants.propertypath);
		Properties p = new Properties();
		p.load(f);
		String value = p.getProperty(key);
		return value;
	}
	public String ReaddatafromExcelStringvalue(String sheet,int row,int cel) throws EncryptedDocumentException, IOException {
		FileInputStream fis =new FileInputStream(IpathConstants.Excellpath);
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cel).getStringCellValue();
		return data;
		
	}
	public double ReaddatafromExcelnumvalue(String sheet,int row,int cel) throws EncryptedDocumentException, IOException {
		FileInputStream fis =new FileInputStream(IpathConstants.Excellpath);
		Workbook wb = WorkbookFactory.create(fis);
		double data = wb.getSheet(sheet).getRow(row).getCell(cel).getNumericCellValue();
		return data;
		
	}
}

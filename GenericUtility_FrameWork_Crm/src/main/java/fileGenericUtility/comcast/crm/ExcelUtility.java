package fileGenericUtility.comcast.crm;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility 
{
	public String getDataFromExcel(String sheetName, int rownum, int celNum) throws Exception
	{
		FileInputStream fis= new FileInputStream("./TestOrTestScriptdata/TestScriptData.xlsx");
		Workbook wrkbk = WorkbookFactory.create(fis);
		String data = wrkbk.getSheet(sheetName).getRow(rownum).getCell(celNum).getStringCellValue();
		
		return data;
		
	}
	public int getRowcount(String sheetName) throws Throwable, Exception
	
	{
		FileInputStream fis=new FileInputStream("./TestOrTestScriptdata/TestScriptData.xlsx");
		Workbook wrkbk = WorkbookFactory.create(fis);
		int rowNum = wrkbk.getSheet(sheetName).getLastRowNum();
		wrkbk.close();

		return rowNum;
		
		
	}
	
	public void setDataIntoExcel(String sheetName, int rowNum, int celNum, String data) throws Exception
	{
		FileInputStream fis=new FileInputStream("./TestOrTestScriptdata/TestScriptData.xlsx");
		Workbook wrkbk = WorkbookFactory.create(fis);
		wrkbk.getSheet(sheetName).getRow(rowNum).createCell(celNum);
		
		FileOutputStream fos=new FileOutputStream("./TestOrTestScriptdata/TestScriptData.xlsx");
		wrkbk.write(fos);
		wrkbk.close();


	}

}

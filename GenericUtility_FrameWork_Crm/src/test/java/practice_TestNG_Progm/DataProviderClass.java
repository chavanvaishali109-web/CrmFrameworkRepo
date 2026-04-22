package practice_TestNG_Progm;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderClass {

	@DataProvider(name="productData")
	public String [][] excelDataProviderMethod() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./TestOrTestScriptdata/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("prodct");
		int rowCount = sheet.getPhysicalNumberOfRows();
		System.out.println(rowCount);
		int cellCount = sheet.getRow(1).getPhysicalNumberOfCells();
		System.out.println(cellCount);
		
		String[][] prodArray = new String [rowCount][cellCount];
		
		for(int i=1;i<rowCount; i++)
		{
			for(int j=0; j< cellCount; j++)
			{
				prodArray[i-1][j]=sheet.getRow(i).getCell(j).toString();
			}	
		}
		
		return prodArray;
		
//		for(String [] prod:prodArray)
//		{
//			for( String data:prod)
//			{
//				System.out.print(data+", ");
//			}
//			System.out.println();
//			
//		}
	}
	
	@Test(dataProvider ="productData" , dataProviderClass = practice_TestNG_Progm.DataProviderClass.class)
	public void testData(String brandName, String productName)
	{
		System.out.println(brandName+"   :  "+productName);
		
	}
	
}

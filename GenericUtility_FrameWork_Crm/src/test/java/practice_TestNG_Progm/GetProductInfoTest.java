package practice_TestNG_Progm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import fileGenericUtility.comcast.crm.ExcelUtility;

public class GetProductInfoTest
{
	@Test(dataProvider="getData")
	public void getProductTest(String brandName, String productName)
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		
		//Search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
		
		//Capture Product
		
		
		String path= "//h2[@aria-label='"+productName+"']/../../../../div/div[3]/div/div/div/div/div/a/span/span/span[2]";
		String price=driver.findElement(By.xpath(path)).getText();
		System.out.println(price);
	}
	
	
	@DataProvider
	public Object[][] getData() throws Exception, Throwable
	{
		ExcelUtility elib=new ExcelUtility ();
		int rowCount = elib.getRowcount("product");
		
		Object[][] objArr= new Object[3][2];
		for(int i=0; i<rowCount; i++)
		{
			objArr[i][0]= elib.getDataFromExcel("prodct", i+1, 0);
			objArr[i][1]= elib.getDataFromExcel("prodct", i+1, 1);
			objArr[i][2]= elib.getDataFromExcel("prodct", i+1, 2);
		}
		
		objArr[0][0]= "iphone";
		objArr[0][1]= "iPhone 15 (128 GB) - Black";
		
		objArr[1][0]= "iphone";
		objArr[1][1]= "iPhone 15 (256 GB) - Black";
		
		objArr[2][0]= "iphone";
		objArr[2][1]= "iPhone 15 (256 GB) - Blue";
		return objArr;
	}

}

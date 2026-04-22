package POM_TestCasesScript;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;

import com.crm.POMobjectRepositoryUtility.LoginPage;
import com.crm.POMobjectRepositoryUtility.OrganizationInfoPage;

import fileGenericUtility.comcast.crm.ExcelUtility;
import fileGenericUtility.comcast.crm.File_GenericUtility;
import webdriverGenericUtility.comcast.crm.JavaUtility;

public class PomClass_CreateContactWithOrgTest 
{
	public static void main(String[] args) throws Exception 
	{
		// Create an Object
		 
		File_GenericUtility fileLib= new File_GenericUtility();
        ExcelUtility eLib= new ExcelUtility();
        JavaUtility Jlib= new JavaUtility();
        
		//step 3: get the value based on key
		String BROWSER=fileLib.getdataFromPropertiesFile("browser");
		String URL=fileLib.getdataFromPropertiesFile("url");
		String USERNAME=fileLib.getdataFromPropertiesFile("username");
		String PASSWORD=fileLib.getdataFromPropertiesFile("password");
			
			Random random=new Random();
			int randomInt= random.nextInt(1000);
			
			//read Test script data from Excel file
			String lastname =eLib.getDataFromExcel("contact", 1, 2) +randomInt;
			String contactLastName =eLib.getDataFromExcel("contact", 1, 2) +randomInt;

			String orgname = eLib.getDataFromExcel("org", 1,2)+ randomInt;
			
			WebDriver driver= null;
			if(BROWSER.equals("chrome"))
			{
			driver=new ChromeDriver();
			}
			else if(BROWSER.equals("firefox")) {
				driver=new FirefoxDriver();
			}
			else if(BROWSER.equals("edge"))
			{
				driver=new EdgeDriver();
			}
			else
			{
				driver= new ChromeDriver();
			}
			
			//step-1 login to app
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get(URL);
			driver.manage().window().maximize();
			
			//LoginPage lp=PageFactory.initElements(driver, LoginPage.class);
			
			/*lp.getusernameEdt().sendKeys("admin");
			lp.getpassword().sendKeys("admin");
			lp.getsubmtbtn().click();*/
			
			LoginPage lp= new LoginPage(driver);
			lp.loginToApp(USERNAME, PASSWORD);
			
			//step-2 :Navigate to Organization Module

			
			OrganizationInfoPage op= new OrganizationInfoPage(driver);
			
			
			//step-3 :click on "create Organization" Button

			
			//step-2 :Enter all the details & create new Organization 

			
			//Verify the Header Info
			
//			String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//			
//			if(headerinfo.contains(orgname))
//			{
//				System.out.println(orgname +"is verified===Pass");
//			}
//			else {
//				System.out.println(orgname +"is verified===Fail");
//
//			}
//			
//			driver.findElement(By.linkText("Contacts")).click();
//			driver.findElement(By.xpath("//img [@title='Create Contact...']")).click();
//			driver.findElement(By.name("lastname")).sendKeys(contactLastName);
//			
//			driver.findElement(By.xpath("//input[@name= 'account_name']/following-sibling::img")).click();
//			
//			//Switch to Child Window
//			
//			Set<String> windowset = driver.getWindowHandles();
//			Iterator<String> iterator = windowset.iterator();
//			while(iterator.hasNext())
//			{
//				String windowId = iterator.next();
//				driver.switchTo().window(windowId);
//				
//				String actual_url = driver.getCurrentUrl();
//				if(actual_url.contains("module=Accounts"))
//				{
//					break;
//				}
//				
//				
//			}
//			
//			
//			driver.findElement(By.name("search_text")).sendKeys(orgname);
//			driver.findElement(By.name("search")).click();
//			//driver.findElement(By.xpath("//a[text()='zxzxzx']")).click();)
//
//			driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
//			
//			//Switch to Parent Window
//			
//			Set<String> windowset1 = driver.getWindowHandles();
//			Iterator<String> iterator1 = windowset1.iterator();
//			while(iterator1.hasNext())
//			{
//				String windowId = iterator1.next();
//				driver.switchTo().window(windowId);
//				
//				String actual_url = driver.getCurrentUrl();
//				if(actual_url.contains("Contacts&action"))
//				{
//					break;
//				}
//				
//				
//			}
//			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//
//			
//			//Verify the Header
//			headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//			
//			if(headerinfo.contains(orgname))
//			{
//				System.out.println(orgname +"is verified===Pass");
//			}
//			else {
//				System.out.println(orgname +"is verified===Fail");
//
//			}
//			
//			String actlOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
//
//			System.out.println(actlOrgName);
//			
//			if(actlOrgName.trim().equals(orgname))
//			{
//				System.out.println(orgname +"is created===Pass");
//			}
//			else {
//				System.out.println(orgname +"is created===Fail");
//
//			}
//			
//			
		}
		
}



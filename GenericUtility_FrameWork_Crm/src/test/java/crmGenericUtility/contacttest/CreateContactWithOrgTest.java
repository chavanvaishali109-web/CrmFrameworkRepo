package crmGenericUtility.contacttest;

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

public class CreateContactWithOrgTest {

	public static void main(String[] args) throws Exception 
	{
		FileInputStream fis=new FileInputStream("./configAppdata_GenericUtility/commondata.properties");
		Properties propObj=new Properties();
		propObj.load(fis);
		

		//step 3: get the value based on key
		String BROWSER=propObj.getProperty("browser");
		String URL=propObj.getProperty("url");
		String USERNAME=propObj.getProperty("username");
		String PASSWORD=propObj.getProperty("password");
			
			Random random=new Random();
			int randomInt= random.nextInt(1000);
			
			//read Test script data from Excel file
			FileInputStream fiss=new FileInputStream("./TestOrTestScriptdata/TestScriptData.xlsx");
			Workbook wb = WorkbookFactory.create(fiss);
			Sheet sh = wb.getSheet("contact");
			Row row=sh.getRow(7);
			String orgname = row.getCell(2).toString()+randomInt;
			String contactLastName = row.getCell(3).toString();
			wb.close();
			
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
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get(URL);
			driver.manage().window().maximize();
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			driver.findElement(By.xpath("//input[@type='button']")).click();
		
//			Actions act=new Actions(driver);
//			act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG'"))).perform();
//			driver.findElement(By.linkText("Sign Out")).click();
			
			
			//Verify the Header Info
			
			String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			
			if(headerinfo.contains(orgname))
			{
				System.out.println(orgname +"is verified===Pass");
			}
			else {
				System.out.println(orgname +"is verified===Fail");

			}
			
			driver.findElement(By.linkText("Contacts")).click();
			driver.findElement(By.xpath("//img [@title='Create Contact...']")).click();
			driver.findElement(By.name("lastname")).sendKeys(contactLastName);
			
			driver.findElement(By.xpath("//input[@name= 'account_name']/following-sibling::img")).click();
			
			//Switch to Child Window
			
			Set<String> windowset = driver.getWindowHandles();
			Iterator<String> iterator = windowset.iterator();
			while(iterator.hasNext())
			{
				String windowId = iterator.next();
				driver.switchTo().window(windowId);
				
				String actual_url = driver.getCurrentUrl();
				if(actual_url.contains("module=Accounts"))
				{
					break;
				}
				
				
			}
			
			
			driver.findElement(By.name("search_text")).sendKeys(orgname);
			driver.findElement(By.name("search")).click();
			//driver.findElement(By.xpath("//a[text()='zxzxzx']")).click();)

			driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
			
			//Switch to Parent Window
			
			Set<String> windowset1 = driver.getWindowHandles();
			Iterator<String> iterator1 = windowset1.iterator();
			while(iterator1.hasNext())
			{
				String windowId = iterator1.next();
				driver.switchTo().window(windowId);
				
				String actual_url = driver.getCurrentUrl();
				if(actual_url.contains("Contacts&action"))
				{
					break;
				}
				
				
			}
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

			
			//Verify the Header
			headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			
			if(headerinfo.contains(orgname))
			{
				System.out.println(orgname +"is verified===Pass");
			}
			else {
				System.out.println(orgname +"is verified===Fail");

			}
			
			String actlOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();

			System.out.println(actlOrgName);
			
			if(actlOrgName.trim().equals(orgname))
			{
				System.out.println(orgname +"is created===Pass");
			}
			else {
				System.out.println(orgname +"is created===Fail");

			}
			
			
		}
		
}

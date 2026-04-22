package crm_GenericUtility.Orgtest;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.interactions.Actions;


public class CreateOrgwithSupportDateTest {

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
			Sheet sh = wb.getSheet("org");
			Row row=sh.getRow(4);
			String orgname = row.getCell(2).toString()+randomInt;
			String phoneNumber = row.getCell(3).getStringCellValue();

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
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			driver.findElement(By.id("phone")).sendKeys(phoneNumber);
			driver.findElement(By.xpath("//input[@type='button']")).click();
		Thread.sleep(2000);
			driver.findElement(By.linkText("Contacts")).click();
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			driver.findElement(By.name("lastname")).sendKeys("yymmdd");
			Date dateObj =new Date();
			//System.out.println(dateObj.toString());
			
			//TO get the date 
			SimpleDateFormat simpdate= new SimpleDateFormat("yyyy-mm-dd");
		String startdate=simpdate.format(dateObj);
		//System.out.println("Actual Date: " +actualdate);
		
		SimpleDateFormat simpdate1= new SimpleDateFormat("yyyy-MM-dd");

		Calendar calendr = simpdate1.getCalendar();
		calendr.add(Calendar.DAY_OF_MONTH, -30);
		
		String endDate = simpdate1.format(calendr.getTime());
		//System.out.println("Before Date: "+daterequireformt);
			
			driver.findElement(By.name("support_start_date")).clear();
			driver.findElement(By.name("support_start_date")).sendKeys(startdate);
			
			driver.findElement(By.name("support_end_date")).clear();
			driver.findElement(By.name("support_end_date")).sendKeys(endDate);
			
			driver.switchTo().alert().dismiss();
			
			
			
			driver.findElement(By.xpath("//input[@class='crmButton small save']")).click();
			//String actStartDate = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			
			String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();

			if(actStartDate.equals(startdate))
			{
				System.out.println(startdate +"is verified===Pass");
			}
			else {
				System.out.println(startdate +"is verified===Fail");

			}
			
			String actEndDate= driver.findElement(By.id("dtlview_Support End Date")).getText();

			if(actEndDate.equals(endDate))
			{
				System.out.println(endDate +"is created===Pass");
			}
			else {
				System.out.println(endDate +"is created===Fail");

			}
		}	
	
	}

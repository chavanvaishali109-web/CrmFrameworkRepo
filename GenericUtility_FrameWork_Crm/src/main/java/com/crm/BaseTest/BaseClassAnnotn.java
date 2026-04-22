package com.crm.BaseTest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.POMobjectRepositoryUtility.HomePage;
import com.crm.POMobjectRepositoryUtility.LoginPage;

import databaseGenericUtility.comcast.crm.DatabaseUtility;
import fileGenericUtility.comcast.crm.ExcelUtility;
import fileGenericUtility.comcast.crm.File_GenericUtility;
import webdriverGenericUtility.comcast.crm.JavaUtility;

public class BaseClassAnnotn 
{	
	public DatabaseUtility dblib= new DatabaseUtility();
	public File_GenericUtility flib= new File_GenericUtility();
	public ExcelUtility eLib= new ExcelUtility();
	public JavaUtility Jlib= new JavaUtility();
	public ExtentReports report ;
	public ExtentSparkReporter spark;

	public WebDriver driver ;

	public static WebDriver sdriver= null;

	
		@BeforeSuite
		public void configBS() throws SQLException
		{
			System.out.println("BeforeSuite==Connect to DataBase, Report Config==");
			dblib.getDbConnection(null, null, null);
			
			//Spark report config
			//ExtentSparkReporter spark =
					new ExtentSparkReporter("./AdvanceReport/report.html");
			spark.config().setDocumentTitle("CRM Test Suite Result");
			spark.config().setReportName("CRM Report");
			spark.config().setTheme(Theme.DARK);
			
			//Add Env information & create test
			 report = new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("OS", "Windows-10");
			report.setSystemInfo("BROWSER", "CHROME-100");			

		}	
		
		@Parameters("BROWSER")
		
		@BeforeClass
		public void configBC(String browser) throws Exception
		{
			System.out.println("===Launch the Browser==");
			String BROWSER = browser;
					//flib.getdataFromPropertiesFile("browser");
			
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
			sdriver=driver;
		}
		
		@BeforeMethod
		public void configBM() throws Exception
		{
			System.out.println("==Login===");
			
			String URL=flib.getdataFromPropertiesFile("url");
			String USERNAME=flib.getdataFromPropertiesFile("username");
			String PASSWORD=flib.getdataFromPropertiesFile("password");
			
			LoginPage lp= new LoginPage(driver);
			lp.loginToApp(URL, USERNAME, PASSWORD);
		}
			
		@AfterMethod
		public void configAM()
		{
			System.out.println("==LogOut==");
			HomePage hp= new HomePage(driver);
			hp.logout();
		}
		
		@AfterClass
		public void configAC() 
		{
			System.out.println("==Close the Browser");
			driver.quit();
		}
		
		@AfterSuite
		public void configAS() throws Exception
		{
			System.out.println("AfterSuite==Close DataBase, Report Backup==");
			dblib.closeDbconnection();	
			report.flush();
		}
}

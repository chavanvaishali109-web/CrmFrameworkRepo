package POM_TestCasesScript;

import java.time.Duration;
import java.util.Random;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.crm.POMobjectRepositoryUtility.HomePage;
import com.crm.POMobjectRepositoryUtility.LoginPage;

import fileGenericUtility.comcast.crm.ExcelUtility;
import fileGenericUtility.comcast.crm.File_GenericUtility;
import webdriverGenericUtility.comcast.crm.JavaUtility;

public class PomClass_CreateOrgTest
{
	public static void main(String[] args) throws Exception
	{
		 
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
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get(URL);
			
			
			LoginPage lp= new LoginPage(driver);
			lp.loginToApp(USERNAME, PASSWORD);
	
			
			HomePage hp = new HomePage(driver);
			hp.getorgLink();
		
			
			}
		}	
	


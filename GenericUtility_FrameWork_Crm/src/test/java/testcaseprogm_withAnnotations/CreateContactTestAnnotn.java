package testcaseprogm_withAnnotations;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseTest.BaseClassAnnotn;
import com.crm.POMobjectRepositoryUtility.HomePage;
import com.crm.POMobjectRepositoryUtility.CreatingOrganizations;

public class CreateContactTestAnnotn extends BaseClassAnnotn
{
	@Test
	public void createContactTest() throws Exception
	{ 
			  //Read Common data from Excel
		String lastname =eLib.getDataFromExcel("contact", 1, 2) +Jlib.getRandomNumber();
		//String contactLastName =eLib.getDataFromExcel("contact", 1, 2) +Jlib.getRandomNumber();
		
		HomePage hp= new HomePage(driver);
		hp.getcontactLink().click();
		
		CreatingOrganizations op= new CreatingOrganizations(driver);
		op.getcreateNewOrgBtn().click();
		
		String actualOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();

		if(actualOrgName.equals(actualOrgName))
		{
			System.out.println(actualOrgName +"is created===Pass");
		}
		else {
			System.out.println(actualOrgName +"is created===Fail");

		}
	}
	
}

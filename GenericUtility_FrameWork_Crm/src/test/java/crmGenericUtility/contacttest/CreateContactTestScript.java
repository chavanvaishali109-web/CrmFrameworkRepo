package crmGenericUtility.contacttest;

import org.testng.annotations.Test;

import com.crm.BaseTest.BaseClassAnnotn;
import com.crm.POMobjectRepositoryUtility.CreatingContact;
import com.crm.POMobjectRepositoryUtility.CreatingOrganizations;
import com.crm.POMobjectRepositoryUtility.HomePage;

/**
 * @author Vaishali
 * 
 */
public class CreateContactTestScript extends BaseClassAnnotn
{
	@Test(groups = {"smokeTest"})
	public void createcontactTest() throws Throwable
	{
		String lastname = eLib.getDataFromExcel("contact", 1, 2)+ Jlib.getRandomNumber();
		HomePage hp = new HomePage(driver);
		hp.getcontactLink().click();
		
		CreatingContact cc= new CreatingContact(driver);
		cc.getCreateNewBtn().click();
		
		CreatingOrganizations Cog = new CreatingOrganizations(driver);
		Cog.getcreateNewOrgBtn();
		
	}

	public void createcontactwithSupportDate() throws Throwable
	{
		String lastname = eLib.getDataFromExcel("contact", 4, 2)+ Jlib.getRandomNumber();
		HomePage hp = new HomePage(driver);
		hp.getcontactLink().click();
		
		CreatingContact cc= new CreatingContact(driver);
		cc.getCreateNewBtn().click();
		

		CreatingOrganizations Cog = new CreatingOrganizations(driver);
		Cog.getcreateNewOrgBtn().click();

	}
}

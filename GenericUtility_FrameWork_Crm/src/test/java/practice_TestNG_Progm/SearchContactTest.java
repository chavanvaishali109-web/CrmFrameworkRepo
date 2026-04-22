package practice_TestNG_Progm;

import org.testng.annotations.Test;

import com.crm.BaseTest.BaseClassAnnotn;
import com.crm.POMobjectRepositoryUtility.LoginPage;


/**
 * test class for contact module
 * 
 */
public class SearchContactTest extends BaseClassAnnotn
{
	/**
	 * Scenario : login()===> navigateContact===>createcontact()===>verify
	 * 
	 */
	@Test
	public void searchcotactTest()
	{
		/*step 1 : Login to App */
		 LoginPage lp = new LoginPage(driver);
		 lp.loginToApp("url", "username", "pas");
		 
		
	}
}

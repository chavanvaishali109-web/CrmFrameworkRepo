package assertionTstNGProgm;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HomepgVerifiction_SoftAseert 
{
	@Test
	public void homepagetest(Method mtd)
	{
		System.out.println(mtd.getName() + "Test1 Start");
		
		SoftAssert Softasrt = new SoftAssert();

		System.out.println("Step--1");
		System.out.println("Step--2");
		
		/* Use HardAssertions for Validations  */
		Assert.assertEquals("Home", "Home-Page");
		
		/* Use SoftAssertions for Validations  */
		System.out.println("Step--3");
		Softasrt.assertEquals("Home-CRM", "Home-CRM");
		
		System.out.println("Step--4");

		Softasrt.assertAll();
		System.out.println(mtd.getName() + "Test1 End");

	}
	
	@Test
	public void loginpagetest(Method mtd) 
	{
		SoftAssert Softasrt = new SoftAssert();
		System.out.println(mtd.getName() + "Test2 start");
		System.out.println("Step--1");
		System.out.println("Step--2");
		
		/* Use SoftAssertions for Validations  */
		Softasrt.assertTrue(true);
		
		System.out.println("Step--3");
		
		
		System.out.println("Step--4");	
	System.out.println(mtd.getName() + "Test2 End");
	}
}

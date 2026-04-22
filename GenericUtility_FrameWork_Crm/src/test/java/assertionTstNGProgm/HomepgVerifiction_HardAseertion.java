package assertionTstNGProgm;

import static org.testng.Assert.assertTrue;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomepgVerifiction_HardAseertion 
{
	@Test
	public void homepagetest(Method mtd)
	{
		System.out.println("Step--1");
		System.out.println("Step--2");
		
		/* Use HardAssertions for Validations  */
		Assert.assertEquals("Home", "Home-Page");
		
		System.out.println("Step--3");
		Assert.assertEquals("Home-CRM", "Home-CRM");
		
		System.out.println("Step--4");

		
		System.out.println(mtd.getName() + "Test1 End");

	}
	
	@Test
	public void loginpagetest(Method mtd) 
	{
		System.out.println(mtd.getName() + "Test2 start");
		System.out.println("Step--1");
		System.out.println("Step--2");
		
		/* Use HardAssertions for Validations  */
		Assert.assertTrue(true);
		
		System.out.println("Step--3");
		
		
		System.out.println("Step--4");	
	System.out.println(mtd.getName() + "Test1 End");
	}
}

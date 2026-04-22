package listener_Programs;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseTest.BaseClassAnnotn;

@Listeners(com.crm.Listener_Utility.ListenerImplementationClass.class)
public class Progm_Listerners extends BaseClassAnnotn
{
	@Test
	public void createInvoiceTest()
	{
		System.out.println("execute createInvoiceTest");
		String title = driver.getTitle();
		System.out.println(title);
		
		Assert.assertEquals(title, "Login");
		
		System.out.println("execute Step--1");
		System.out.println("Step--2");
		System.out.println("Step--3");
		System.out.println("Step--4");
	}
	
	@Test
	public void InvoicewithContactTest()
	{
		System.out.println("execute Step--1");
		System.out.println("Step--2");
		System.out.println("Step--3");
		System.out.println("Step--4");		
	}
	
	@Test
	public void ontactTest()
	{
		
	}

}

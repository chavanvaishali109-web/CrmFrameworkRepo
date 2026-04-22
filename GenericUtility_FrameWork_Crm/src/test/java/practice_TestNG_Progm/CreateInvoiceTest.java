package practice_TestNG_Progm;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.crm.Listener_Utility.ListenerImplementationClass.class)
public class CreateInvoiceTest 
{
	@Test //(retryAnalyzer = com.crm.Listener_Utility.RetryListener.class)
	public void activateSim()
	{
		System.out.println("execute CreateInvoiceTest");

		Assert.assertEquals("", "Login");

		
		System.out.println("execute Step--1");
		System.out.println("Step--2");
		System.out.println("Step--3");
		System.out.println("Step--4");
	}

}

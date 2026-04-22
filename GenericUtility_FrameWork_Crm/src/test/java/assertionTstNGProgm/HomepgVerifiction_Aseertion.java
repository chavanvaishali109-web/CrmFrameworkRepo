package assertionTstNGProgm;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomepgVerifiction_Aseertion 
{
	@Test
	public void homepagetest(Method mtd)
	{
		System.out.println(mtd.getName() + "Test1 start");
		String expectedPage = "Home";
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://localhost:8888/");
		
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		
		String actultitle = driver.findElement(By.xpath("//	a[contains(text(), 'Home')]")).getText();

//		if(actultitle.trim().equals(expectedPage))
//		{System.out.println(expectedPage + "Page is verified===Pass");}
//		else{System.out.println(expectedPage + "Page is verified===Fail");}
		
		
		/* Use HardAssertions for Validations  */
		Assert.assertEquals(actultitle, expectedPage);
		System.out.println(mtd.getName() + "Test1 End");

	}
	
	@Test
	public void loginpagetest(Method mtd) 
	{
		System.out.println(mtd.getName() + "Test2 start");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://localhost:8888/");
		

		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		
		boolean status = driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isEnabled();
//		if(status)
//		{System.out.println("Logo is verified===Pass");}
//		else
//		{System.out.println("Logo is not verified===Fail");}
//		
		/* Use HardAssertions for Validations  */
		Assert.assertTrue(status);
		
		
	driver.quit();
	System.out.println(mtd.getName() + "Test1 End");
	}
}

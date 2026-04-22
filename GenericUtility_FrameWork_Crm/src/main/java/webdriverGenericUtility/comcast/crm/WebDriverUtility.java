package webdriverGenericUtility.comcast.crm;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility 
{
		public void waitforPageLoad(WebDriver driver) 
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
		}
		
	public void waitforElementPresent(WebDriver driver, WebElement element)
	{
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until((ExpectedConditions.visibilityOf(element)));
	}

	public void switchNewBrowserTab(WebDriver driver)
	{
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();
		while(it.hasNext())
		{
			String windwId = it.next();
			driver.switchTo().window(windwId);
			String actulurl = driver.getCurrentUrl();
			if(actulurl.contains("module=Accounts"))
			{
				break;
			}
		}
	}
	
	public void switchToTabontitle(WebDriver driver, String partialTitle)
	{
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();
		
		while(it.hasNext())
		{
			String windwid = it.next();
			driver.switchTo().window(windwid);
			String actualUrl = driver.getTitle();
			
			if(actualUrl.contains(partialTitle))
			{
				break;
			}
		}
	}
	
	public void switchtoFrame(WebDriver driver, int index)
	{
		driver.switchTo().frame(index);
	}
	
	public void switchtoFrame(WebDriver driver, String nameID)
	{
		driver.switchTo().frame(nameID);
	}
	
	public void switchtoFrame(WebDriver driver, WebElement element)
	{
		driver.switchTo().frame(element);
	}
	public void switchtoAlert(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	
	public void switchtoAlertandCancel(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	
	public void select(WebElement element, String text)
	{
		Select sel =new Select(element);
		sel.selectByVisibleText(text);
	}
	
	public void select(WebElement element, int index)
	{
		Select sel =new Select(element);
		sel.selectByIndex(index);
	}
	public void mouseMovementOnElement(WebDriver driver, WebElement element)
	{
		Actions act =new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void doubleclick(WebDriver driver, WebElement element)
	{
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();
	}
	
}

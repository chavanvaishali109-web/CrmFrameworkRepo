package com.crm.POMobjectRepositoryUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import webdriverGenericUtility.comcast.crm.WebDriverUtility;

/**
 * @author Vaishali
 * 
 * Contains Login Page elements & business lib like login()
 * 
 */

public class LoginPage extends WebDriverUtility
{
//Rule-1 Create a separate java class

	WebDriver driver;							//Rule-3 Object Initialization
	
	public LoginPage(WebDriver driver)			//Rule-2 Object Creation 

	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement usrpassword;
	
	@FindBy(id="submitButton")
	private WebElement submtbtn;
	
	public WebElement getusernameEdt()				//Rule-4 Object Encapsulation

	{
		return usernameEdt;
	}
	
	public WebElement getpassword()
	{
		return usrpassword;
	}
	
	public WebElement getsubmtbtn()
	{
		return submtbtn;
	}
	
	
	/**
	 * LOgin to app using usernaem,password
	 * @param url
	 * @param username
	 * @param password
	 */
	
	
	//Rule-5 Provide Action
	public void loginToApp(String url,String username, String password)
	{
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		waitforPageLoad(driver);
		
		driver.manage().window().maximize();
		driver.get(url);
		usernameEdt.sendKeys(username);
		usrpassword.sendKeys(password);
		submtbtn.click();

	}
}

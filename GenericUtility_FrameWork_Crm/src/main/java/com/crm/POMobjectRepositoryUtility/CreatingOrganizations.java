package com.crm.POMobjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingOrganizations
{
	WebDriver driver;
	public CreatingOrganizations(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="img[@alt='Create Organization...']")
	private WebElement createNewOrgBtn;
	
	public WebElement getcreateNewOrgBtn()
	{
		return createNewOrgBtn;
		
	}

	
	
}

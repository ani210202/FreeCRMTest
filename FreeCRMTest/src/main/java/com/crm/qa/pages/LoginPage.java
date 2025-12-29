package com.crm.qa.pages;

import static com.crm.qa.base.TestBase.driver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;

public class LoginPage extends TestBase {
	
	//page factory or object repository
	
	@FindBy(name = "user-name")
	WebElement username;
	
	@FindBy(name = "password")
	WebElement password;
	
	@FindBy(name="login-button")
	WebElement loginBtn;
	
	@FindBy(xpath = "//div[@class='login_logo']")
	WebElement loginLogo;
	
	//Initializing the page objects
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	public String validateLoginPageTitle() {
		return driver.getTitle();
	}
	
	public boolean validateLoginPageText() {
		return loginLogo.isDisplayed();
	}
	
	public ProductPage login(String un, String pwd) {
		username.sendKeys(un);
		password.sendKeys(pwd);
		loginBtn.click();
		
		return new ProductPage();
	}

	

}

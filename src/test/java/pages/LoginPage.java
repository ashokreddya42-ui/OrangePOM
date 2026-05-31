package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClass;

public class LoginPage {
	WebDriver driver;

		//locators
	@FindBy(name="username")
	WebElement enterUserName;
	@FindBy(name="password")
	WebElement enterPassword;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement clickOnLoginBtn;
	
	public LoginPage() {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		
		public void enterUName(String username) {
			enterUserName.sendKeys("username");
			
		}
		public void enterPassword(String password) {
			enterPassword.sendKeys("passwordText");
		}
		
		public void clickLoginbtn() {
			clickOnLoginBtn.click();
		}
		
		
	}


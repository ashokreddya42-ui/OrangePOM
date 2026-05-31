package tests;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class Login extends BaseClass{
	WebDriver driver;

	    @Test
	    public void login() {   
	        
	        LoginPage lp = new LoginPage();
	        lp.enterUName("Admin");
	        lp.enterPassword("admin123");
	        lp.clickLoginbtn();
	    

	       // Assert.assertEquals(lp.getDashboardText(), "Dashboard");
	    }
	}

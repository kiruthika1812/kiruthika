package org.maven.project;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.Test;

public class LoginDataProvider extends BaseClass1 {
	  

	    @Test(dataProvider = "LoginData", dataProviderClass = Sample.class)

	    public void loginTest(String email, String password) {

	        
	    	browserLaunch();
	        getUrl("https://phptravels.net/login");
	        maximise();

	        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

	        HomePage h = new HomePage();

	        h.getEmail().sendKeys(email);
	        h.getPassword().sendKeys(password);
	        h.getLoginButton().click();

	        System.out.println("Login Tested with: " + email + " | " + password);

	        driver.quit();
	    }
	}



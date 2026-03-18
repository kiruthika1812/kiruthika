package org.maven.project;


	import java.util.concurrent.TimeUnit;

	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;

	public class LoginCrossBrowser extends BaseClass1 {

	    @Parameters("browsers")

	    @Test
	    public void loginTest(String browsers) {

	        browser(browsers);

	        getUrl("https://phptravels.net/login");

	        maximise();

	        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

	        HomePage h = new HomePage();

	        h.getEmail().sendKeys("user@phptravels.com");
	        h.getPassword().sendKeys("demouser");

	        h.getLoginButton().click();

	        System.out.println("Login executed successfully in " + browsers);

	    }
	}



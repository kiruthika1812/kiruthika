package org.maven.project;

import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Ignore;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;




public class A extends BaseClass1{
	@BeforeMethod
	public void Launch() {
	browserLaunch();
    getUrl("https://phptravels.net/");
    maximise();
    driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
	}
	

	@Parameters({"username","password"})
	@Test(priority=1,invocationCount=1)
	public void Set(String user,String pass) {
        HomePage h=new HomePage();
        h.getLoginMenu().click();
        h.getEmail().sendKeys(user);
        h.getPassword().sendKeys(pass);
        h.getLoginButton().click();
        String title = driver.getTitle();
        Assert.assertFalse(title.contains("Dashboard"), "Login Failed");

           
		
	}
	
	@Test(priority=0)
	public void SignUp() throws IOException {
		SoftAssert sa = new SoftAssert();
        Registration r=new Registration();
        r.getLoginMenu().click();
        r.getSignUp().click();
        boolean signupPage = driver.getTitle().contains("Signup");
        sa.assertTrue(signupPage, "Signup page not loaded");
        r.getFirstName().sendKeys("kiruthika");
        r.getLastName().sendKeys("s");
        r.getEmail().sendKeys("kiruthikaa.s2002@gmail.com");
        boolean emailField = r.getEmail().isDisplayed();
        sa.assertTrue(emailField,"Email field not displayed");
		r.getPassword().sendKeys("KIRUthika@2002");
		r.getConfirmPassword().sendKeys("KIRUthika@2002");
		 // Get security question
        String question = r.getSecurityQuestion().getText();

        // Print question in console
        System.out.println("Security Question: " + question);

        // Take answer from console
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Answer: ");
        String answer = sc.nextLine();

        // Enter answer in textbox
        r.getSecurityAnswer().sendKeys(answer);

        r.getCheck().click();
        r.getSubmit().click();
		takeScreenshot("SignUpPage");
		System.out.println("Signup executed successfully");
		
	}
	@AfterMethod
	public void close() {
		closebrowser();
	}
	

}



package org.maven.project;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Registration extends BaseClass1 {
	public Registration() {
		PageFactory.initElements(driver,this);
	} 
	@FindBy(xpath = "//span[text()='login'][1]")
    private WebElement loginMenu;
	public WebElement getLoginMenu() {
		return loginMenu;
	}
	@FindBy(xpath="//a[text()='Signup']")
	private WebElement SignUp;
	public WebElement getSignUp() {
		return SignUp;
		
	}
	@FindBy(id="first_name")
	private WebElement FirstName;
	public WebElement getFirstName() {
		return FirstName;
	}
	@FindBy(id="last_name")
	private WebElement LastName;
	public WebElement getLastName() {
		return LastName;
	}
	@FindBy(id="email")
	private WebElement Email;
	public WebElement getEmail() {
		return Email;
	}
	@FindBy(id="password")
	private WebElement Password;
	public WebElement getPassword() {
		return Password;
	
}
	@FindBy(id="confirm_password")
	private WebElement ConfirmPassword;
	public WebElement getConfirmPassword() {
		return ConfirmPassword;
	}
	@FindBy(xpath="//label[contains(text(),'Security')]")
    private WebElement securityQuestion;

    public WebElement getSecurityQuestion() {
        return securityQuestion;
    }

    
    @FindBy(id="captcha_answer")
    private WebElement securityAnswer;

    public WebElement getSecurityAnswer() {
        return securityAnswer;
    }
    @FindBy(xpath="(//span[text()='check'])[5]")
    private WebElement check;

    public WebElement getCheck() {
        return check;
    }

    @FindBy(xpath="//button[@type='submit']")
    private WebElement submit;

    public WebElement getSubmit() {
        return submit;
    }
}
	

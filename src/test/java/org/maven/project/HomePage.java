package org.maven.project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseClass1 {
	public HomePage() {
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//span[text()='login'][1]")
    private WebElement loginMenu;
	public WebElement getLoginMenu() {
		return loginMenu;
	}
	@FindBy(name = "email")
    private WebElement email;
	public WebElement getEmail() {
		return email;
	}
	@FindBy(name = "password")
    private WebElement password;
	public WebElement getPassword() {
		return password;
	}
	@FindBy(xpath = "//span[@class='flex items-center justify-center gap-2'][1]")
    private WebElement loginButton;
	public WebElement getLoginButton() {
		return loginButton;
	}	
	}
package org.maven.project;

	import java.awt.AWTException;
	import java.io.IOException;
	import java.util.concurrent.TimeUnit;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.Select;

	public class TestingWebsite extends BaseClass1{

		public static void main(String[] args) throws InterruptedException, IOException, AWTException {

	        browserLaunch();
	        //getUrl("https://phptravels.net/");
	        getUrl("https://www.facebook.com");
	        maximise();
	        driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
	       
	        //Thread.sleep(20000);
	        //WebElement login=driver.findElement(By.xpath("//span[text()='login'][1]"));
	        //mouseclick(login);
	        //driver.findElement (By.id("email")).sendKeys("user@phptravels.com");
	        //driver.findElement (By.id("password")).sendKeys("demouser");
	       
	        //takeScreenshot("LoginPage");
	        //scrollDown();
	        //WebElement loginbutton=driver.findElement(By.xpath("//span[@class='flex items-center justify-center gap-2'][1]"));
			//mouseHover(loginbutton);
			//pressEnter();
	        //WebElement language=driver.findElement(By.xpath("//span[text()='English'][1]"));
	        //Select s = new Select(language);
	        //s.selectByVisibleText("French");
	        HomePage h=new HomePage();
	        h.getLoginMenu().click();
	        //WebElement email = driver.findElement(By.name("email"));
	        driver.navigate().refresh();
	        //email.sendKeys("user@phptravels.com");
	        h.getEmail().sendKeys("user@phptravels.com");
	        h.getPassword().sendKeys("demouser");
	        h.getLoginButton().click();
	        closebrowser();   
		}
	}



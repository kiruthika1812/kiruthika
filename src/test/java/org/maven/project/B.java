package org.maven.project;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class B extends BaseClass1 {
	@BeforeMethod
	public void Launch() {
		browserLaunch();
        getUrl("https://phptravels.net/");
        maximise();
        driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
	}
	
	@Test(priority=2)
	public void Run() {
		  
        driver.findElement(By.xpath("(//span[text()='USD'])[1]")).click();
        driver.findElement(By.xpath("//span[text()='India']")).click();
        scrollDown();
        

}
	
	@Test(priority=3)
	public void Flight() throws IOException, InterruptedException {		
		driver.findElement(By.xpath("//span[text()='Flights']")).click(); 
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Flights']")).isDisplayed());
        driver.findElement(By.xpath("(//input[@type='text'])[5]")).sendKeys("chennai");
        driver.findElement(By.xpath("//span[text()='Chennai']")).click();
        driver.findElement(By.xpath("(//input[@type='text'])[6]")).sendKeys("dublin");
        driver.findElement(By.xpath("//span[text()='Dublin']")).click();
        driver.findElement (By.name("flights_departure_date")).click();
        driver.findElement(By.xpath("(//div[text()='26'])[6]")).click();
        driver.findElement(By.xpath("//span[text()='Search Flights']")).click();
        Assert.assertFalse(driver.getTitle().contains("Flights"));
        takeScreenshot("Flight");       

		 // Click Book Now
	    driver.findElement(By.xpath("(//span[text()='Book Now'])[1]")).click();

		   

		}
	
	@AfterMethod
	public void Close() {
		closebrowser();
	}
	
	
	
}

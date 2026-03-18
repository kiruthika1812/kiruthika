package org.maven.project;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass1 {
	public static WebDriver driver;
	public static void browser(String bro) {

		

		if(bro.equalsIgnoreCase("Chrome")) {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		}
		else if(bro.equalsIgnoreCase("Edge")) {
			WebDriverManager.edgedriver().setup();

			

			driver=new EdgeDriver();

		}
		else if(bro.equalsIgnoreCase("Firefox")) {
			WebDriverManager.firefoxdriver().setup();

			

			driver=new FirefoxDriver();
		}
		else {

			

			System.err.println("Invalid Browser");

			}
	}

			
	

    public static void browserLaunch() {
       WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();    
    }

    public static void getUrl(String url) {
        driver.get(url);
    }

    public static void maximise() {
        driver.manage().window().maximize();
        } 
    public static void sendbyname(String name,String value) {
    	driver.findElement (By.id(name)).sendKeys(value);
    }
    public static void Xpath(String xpath) {
       driver.findElement(By.xpath(xpath));
    }
    public void selectByText1(WebElement w, String text) {
        Select s = new Select(w);
        s.selectByVisibleText(text);
    }

    public static void mouseHover(WebElement w) {
        Actions a = new Actions(driver);
        a.moveToElement(w).perform();
    }
    public static void mouseclick(WebElement w) {
        Actions a = new Actions(driver);
        a.click(w).perform();
    }
    public static void pressEnter() throws AWTException  {
       Robot r = new Robot();
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyPress(KeyEvent.VK_E);
        r.keyRelease(KeyEvent.VK_E);
        r.keyRelease(KeyEvent.VK_ENTER);
    }
    public static File takeScreenshot(String name) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Users\\Dell\\eclipse-workspace\\MavenProject1\\src\\test\\resources\\Screenshots\\" + name + ".png");
        FileUtils.copyFile(src, dest);
        return dest;
    }
    public static void switchWindow() {
        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) {
            driver.switchTo().window(win);
        }
    }
    public static void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
    }


    public static void selectByText(WebElement element, String text) {
        Select s = new Select(element);
        s.selectByVisibleText(text);
    }
    public static void closebrowser() {
    	driver.quit();
    }
    }






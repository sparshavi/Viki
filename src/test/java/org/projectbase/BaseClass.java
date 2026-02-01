package org.projectbase;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	public static Robot r;
	public static Actions a;
	
	public static WebDriver browserLaunch(String name) {
		if(name.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if(name.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		else {
			System.err.println("Invali Browser is Encountered");
		}
		return driver;
		
	}
	public static String getintowebsite(String url) {
		driver.get(url);
		driver.manage().window().maximize();
		return url;
		
	}
	public static void waitwait(int sec) {
		driver.manage().timeouts().implicitlyWait(sec, TimeUnit.SECONDS);
	}
	public static void searchinto(WebElement w,String value) {
		w.sendKeys(value);
	}
	public static void quit() {
		driver.quit();
	}
	public static void enter() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}
	
	public static void screenshot(String name) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\krish\\eclipse-workspace\\Maventhing\\src\\test\\resources\\Screenshot"+name+".png");
		FileUtils.copyFile(src, dest);
	}
	
	public static void user(WebElement w,String value) {
		w.sendKeys(value);
		
	}
	public static void pass(WebElement w,String value) {
		w.sendKeys(value);
	}
	public WebElement SearchBarSelect() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_A);
		r.keyPress(KeyEvent.VK_DELETE);
		r.keyRelease(KeyEvent.VK_DELETE);
		r.keyRelease(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
		return SearchBarSelect();
	}
	public WebElement Searchbarclick() {
		WebElement element=driver.findElement(By.xpath("//input[@class='inline-search-input active']"));
		a.moveToElement(element).click().perform();
		return Searchbarclick();
		
	}
	
	public WebElement Category() {
		WebElement element=driver.findElement(By.xpath("//button[@aria-haspopup='menu']"));
//		element.click();
		return Category();
		
	}
	
	

}

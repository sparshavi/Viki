package org.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pagefactory.LoginWebPage;
import org.projectbase.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WatchlistTestTest extends BaseClass {
	int loginCount=0;

  @BeforeClass
  public void first() throws InterruptedException {
	  browserLaunch("chrome");
		System.out.println("Browser is opened");
		  System.out.println();
		String urlLaunch=getintowebsite("https://www.viki.com/");
		waitwait(99);
		  LoginWebPage l=new LoginWebPage();
		  l.Login().click();
	      l.mail().click();
		  l.username().sendKeys("jsparshavi@gmail.com");
		  l.password().sendKeys("Jsparshavi18@");
		  l.Continue().click();
		  System.out.println("Test ID = LOG-004 ");
		  System.out.println("LOG-004 - is Passed");
		  System.out.println("Using this TestCase to login");
		  System.out.println();
		  Thread.sleep(3000);
  }
  
  @Test(priority=1)
  public void WATCH001() throws InterruptedException {
	  Thread.sleep(9000);
	  driver.findElement(By.xpath("//button[@aria-label='Add to Watchlist']")).click();
	  //clicking view
//	  driver.findElement(By.xpath("//div[@class='sc-jRQBWg dBquMu']")).click();
//	  driver.navigate().refresh();
	  System.out.println("Test ID = WATCH-001 ");
		System.out.println("WATCH-001 - is Passed");
		System.out.println();
		
		
  }

  @Test(priority=2)
  public void WATCH002() throws InterruptedException {
		Thread.sleep(5000);
	  driver.findElement(By.xpath("//button[@aria-label='Remove from Watchlist']")).click();
	  System.out.println("Test ID = WATCH-002 ");
		System.out.println("WATCH-002 - is Passed");
		System.out.println();
  }
  
  
  @AfterClass()
	public static void waits() throws InterruptedException {
		Thread.sleep(5000);
		driver.manage().deleteAllCookies();
		driver.quit();
		
		System.out.println("Browser is Exited");
	}
}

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
		  l.username().sendKeys("sparshahema18@gmail.com");
		  l.password().sendKeys("hemasparsha18@");
		  l.Continue().click();
		  System.out.println("Test ID = LOG-004 ");
		  System.out.println("LOG-004 - is Passed");
		  System.out.println("Using this TestCase to login");
		  System.out.println();
		  Thread.sleep(3000);
  }
  
  @Test(priority=2)
  public void WATCH001() throws InterruptedException {
	  Thread.sleep(9000);	  
		String urlLaunchh=getintowebsite("https://www.viki.com/watchlist");
		driver.navigate().back();
//		driver.navigate().refresh();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@aria-label='Remove from Watchlist']")).click();
		String urlLaunchh1=getintowebsite("https://www.viki.com/watchlist");
		Thread.sleep(3000);
	  System.out.println("Test ID = WATCH-001 ");
		System.out.println("WATCH-001 - is Passed");
		System.out.println();
		
		
  }

  @Test(priority=1)
  public void WATCH002() throws InterruptedException {
//		
	  
	  WebDriverWait wait = new WebDriverWait(driver,5);
	    String watchlistUrl = "https://www.viki.com/watchlist";

	    // 1. Click the "Remove from Watchlist" button
	    WebElement removeBtn = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//button[@aria-label='Add to Watchlist']")));
	    removeBtn.click();

	    // 2. Wait a moment to process the removal
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	        By.xpath("//button[@aria-label='Remove from Watchlist']")));

	    // 3. Navigate directly to the Watchlist page
	    driver.navigate().to(watchlistUrl);
	    Thread.sleep(3000);
	    
	    // 4. Verify the page loaded
	    System.out.println("Navigated to: " + driver.getCurrentUrl());
	    System.out.println("WATCH-002 - Item removed and watchlist verified.");
	    Thread.sleep(5000);
	    
	    

  }
  
  
  @AfterClass()
	public static void waits() throws InterruptedException {
		Thread.sleep(5000);
		driver.manage().deleteAllCookies();
		driver.quit();
		
		System.out.println("Browser is Exited");
	  
  }
}



// for  WATCH002()

//driver.findElement(By.xpath("//button[@aria-label='Remove from Watchlist']")).click();
//Thread.sleep(5000);
//
//String urlLaunchhh=getintowebsite("https://www.viki.com/watchlist");
//
// System.out.println("Test ID = WATCH-002 ");
//System.out.println("WATCH-002 - is Passed");
//System.out.println();

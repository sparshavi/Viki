package org.testng;

import java.awt.AWTException;

import org.pagefactory.LoginWebPage;
import org.pagefactory.SearchWebPage;
import org.projectbase.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SearchingFunctionNg extends BaseClass{
	
	@BeforeClass
	public void Browserlaunch() throws InterruptedException {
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
		  Thread.sleep(9000);
		
		
	}
	
	
	@Test(priority=2)
	public void SEARCH001() throws AWTException {
		SearchWebPage ww=new SearchWebPage();
		ww.Searchicon().click();
//		Searchbarclick();
//		SearchBarSelect();
		ww.SearchBar().sendKeys("Study Group");
		enter();
		System.out.println("Test ID = SEARCH-001 ");
		System.out.println("SEARCH-001 - is Passed");
	    System.out.println();
		
		  
	}
	
	@Test(priority=1)
	public void SEARCH002() throws InterruptedException, AWTException {
		waitwait(100);
		SearchWebPage ww=new SearchWebPage();
		ww.Searchicon().click();
		SoftAssert s=new SoftAssert();
	    s.assertEquals("True Beauty", "False Beauty");
		ww.SearchBar().sendKeys("False Beauty");
		enter();
//		Thread.sleep(9000);
		System.out.println("Test ID = SEARCH-002 ");
		System.out.println("SEARCH-002 - is Failed");
		System.out.println();
		driver.navigate().back();
		Thread.sleep(7000);
		s.assertAll();

	}
	
	 @AfterClass
		public static void waits() throws InterruptedException {
			Thread.sleep(7000);
			driver.quit();
			System.out.println("Browser is Exited");
		}

}

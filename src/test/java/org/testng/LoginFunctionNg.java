package org.testng;

import org.pagefactory.LoginWebPage;
import org.projectbase.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LoginFunctionNg extends BaseClass {
	
	

	@BeforeClass
	public void Browserlaunch() {
		browserLaunch("chrome");
		System.out.println("Browser is opened");
		  System.out.println();
		String urlLaunch=getintowebsite("https://www.viki.com/");
		
	}
	
	
  @Test(priority=1)
  public void LOG001() throws InterruptedException {
	  waitwait(100);
	  LoginWebPage l=new LoginWebPage();
	  l.Login().click();
      l.mail().click();
      SoftAssert s=new SoftAssert();
      s.assertEquals(null, "The email or password you entered did not match our records. Please double-check and try again.");
	  l.username().sendKeys("sparshahema18@gmail.com");
	  l.password().sendKeys("sparshahema18@");
	  l.Continue().click();
	  System.out.println("Test ID = LOG-001 ");
	  System.out.println("LOG-001 - is Failed");
	  System.out.println();
	  Thread.sleep(9000);
	  driver.navigate().refresh();
	  s.assertAll();
  }
  
  @Test(priority=2)
  public void LOG002() throws InterruptedException {
	  waitwait(100);
	  LoginWebPage l=new LoginWebPage();
	  l.Login().click();
      l.mail().click();
      SoftAssert s=new SoftAssert();
      s.assertEquals(null, "The email or password you entered did not match our records. Please double-check and try again.");
	  l.username().sendKeys("krishsparsha2002@gmail.com");
	  l.password().sendKeys("Girigiri@");
	  l.Continue().click();
	  System.out.println("Test ID = LOG-002 ");
	  System.out.println("LOG-002 - is Failed");
	  System.out.println();
	  Thread.sleep(9000);
	  driver.navigate().refresh();
	  s.assertAll();
  }
  
  @Test(priority=3)
  public void LOG003() throws InterruptedException {
	  waitwait(100);
	  LoginWebPage l=new LoginWebPage();
	  l.Login().click();
      l.mail().click();
      SoftAssert s=new SoftAssert();
      s.assertEquals(null, "The email or password you entered did not match our records. Please double-check and try again.");
	  l.username().sendKeys("hemaspecific@gmail.com");
	  l.password().sendKeys("Sparsha18@");
	  l.Continue().click();
	  System.out.println("Test ID = LOG-003 ");
	  System.out.println("LOG-003 - is Failed");
	  System.out.println();
	  Thread.sleep(9000);
	  driver.navigate().refresh();
	  s.assertAll();
  }
  
  @Test(priority=4)
  public void LOG004() {
	  waitwait(99);
	  LoginWebPage l=new LoginWebPage();
	  l.Login().click();
      l.mail().click();
	  l.username().sendKeys("jsparshavi@gmail.com");
	  l.password().sendKeys("Jsparshavi18@");
	  l.Continue().click();
	  System.out.println("Test ID = LOG-004 ");
	  System.out.println("LOG-004 - is Passed");
	  System.out.println();
  }
  
  @AfterClass
	public static void waits() throws InterruptedException {
		Thread.sleep(9000);
		driver.quit();
		System.out.println("Browser is Exited");
	}
}

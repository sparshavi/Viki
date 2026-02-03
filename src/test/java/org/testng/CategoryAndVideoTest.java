package org.testng;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pagefactory.LoginWebPage;
import org.project.search.HomePage;
import org.projectbase.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CategoryAndVideoTest extends BaseClass {
	
	HomePage home;
	

	@BeforeClass()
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
		  home=new HomePage(driver);
		
		
	}
	

	@Test(priority=1)
	public void VIKI001() throws InterruptedException  {
		
		
		//clicking the Categories in this selecting the Korea
		home.navigatecate();
		System.out.println("Test ID = VIKI-001 ");
		System.out.println("VIKI-001 - is Passed");
		System.out.println();
		

	}
	
	@Test(priority=2)
	public void VIKI002() throws InterruptedException {
		
		//
		driver.get("https://www.viki.com/");
		home.navigatecate();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//button[@class='sc-3a4813da-0 gbxIDb'])[3]")).click();
		System.out.println("Test ID = VIKI-002 ");
		System.out.println("VIKI-002 - is Passed");
		System.out.println();

	}
	
	@Test(priority=3)
	public void VIKI003() throws InterruptedException {
		Thread.sleep(3000);
		driver.get("https://www.viki.com/");
		home.navigatecate();
		Thread.sleep(3000);

//		driver.findElement(By.xpath("(//span[@class='sc-bQtKYq drXoXe'])[2]")).click();
		driver.findElement(By.xpath("(//button[@class='sc-3a4813da-0 gbxIDb'])[3]")).click();
		driver.findElement(By.xpath("//span[@class='sc-bQtKYq drXoXe']")).click();
		System.out.println("Test ID = VIKI-003 ");
		System.out.println("VIKI-003 - is Passed");
		System.out.println();

	}
	@Test(priority=4)
	public void VIKI4004() throws InterruptedException {
		driver.get("https://www.viki.com/");
		home.navigatecate();
		Thread.sleep(3000);


		//clicking the second series
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//button[@class='sc-3a4813da-0 gbxIDb'])[3]")).click();
		driver.findElement(By.xpath("//span[@class='sc-bQtKYq drXoXe']")).click();

		//playing the trailer of the series
		driver.findElement(By.xpath("//div[@class='sc-5e0a1914-0 jlbxpY']")).click();
		Thread.sleep(3000);
		
		System.out.println("Test ID = VIKI-004 ");
		System.out.println("VIKI-004 - is Passed");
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








//l.username().sendKeys("sparshahema18@gmail.com");
//l.password().sendKeys("hemasparsha18@");


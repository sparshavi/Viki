package org.testng;

import org.pagefactory.LoginWebPage;
import org.projectbase.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LogintestNG extends BaseClass{
	
	@BeforeClass(groups= {"no"})
	public static void Browserlaunch() {
		browserLaunch("chrome");
		System.out.println("Browser is opened");
		
	}
//	@Parameters({"mail","pass"})
	@Test(dataProvider="login",groups= {"no"})
	public void website(String mail,String pass) throws InterruptedException {
		String urlLaunch=getintowebsite("https://www.viki.com/");
		waitwait(100);
		LoginWebPage l=new LoginWebPage();
		l.Login().click();
		l.mail().click();
		l.username().sendKeys(mail);
		l.password().sendKeys(pass);
		l.Continue().click();
		Thread.sleep(5000);
//		<parameter name="mail" value="jsparshavi@gmail.com"></parameter>
//		<parameter name="pass" value="Jsparshavi18@"></parameter>


	}
	
	@AfterClass(groups= {"no"})
	public static void waits() throws InterruptedException {
		Thread.sleep(9000);
		driver.quit();
	}
	
//	@DataProvider(name="login")
//	private Object[][] data() {
//		Object [][]obj=new Object[][] {
//			{"sparshahema18@gmail.com","hemasparsha18@"}, //mail-wrong pass-wrong
//			{"krishsparsha2002@gmail.com","Girigiri@"},    //mail-correct pass-wrong
//			{"hemaspecific@gmail.com","Sparsha18@"},      //mail-wrong  pass-correct
//			{"jsparshavi@gmail.com","Jsparshavi18@"},     //mail-correct pass-correct
//
//		};
//		return obj;
//	}
	
//	@Test
//	public void sendingvalue() {
//		
//		
//	}
	

}






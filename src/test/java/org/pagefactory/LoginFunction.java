package org.pagefactory;

import java.io.IOException;

import org.openqa.selenium.By;
import org.projectbase.BaseClass;

public class LoginFunction extends BaseClass {
	public static void main(String[] args) throws IOException, InterruptedException {
		browserLaunch("chrome");
		String urlLaunch=getintowebsite("https://www.viki.com/");
		waitwait(10);
		LoginWebPage l=new LoginWebPage();
		l.Login().click();
		l.mail().click();
		l.logindata();
//		l.username().sendKeys("jsparshavi@gmail.com");
//		l.password().sendKeys("Jsparshavi18@");
		Thread.sleep(2000);
		l.Continue().click();
		
		
		


	}
	

}

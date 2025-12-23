package org.pagefactory;

import org.openqa.selenium.By;
import org.projectbase.BaseClass;

public class LoginFunction extends BaseClass {
	public static void main(String[] args) {
		browserLaunch("chrome");
		String urlLaunch=getintowebsite("https://www.viki.com/");
		waitwait(10);
		LoginWebPage l=new LoginWebPage();
		l.Login().click();
		l.mail().click();
		l.username().sendKeys("jsparshavi@gmail.com");
		l.password().sendKeys("Jsparshavi18@");
		l.Continue().click();


	}
	

}

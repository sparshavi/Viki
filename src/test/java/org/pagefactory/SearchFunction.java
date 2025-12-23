package org.pagefactory;

import java.awt.AWTException;

public class SearchFunction extends LoginFunction{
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
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//searching the Content
		SearchWebPage ww=new SearchWebPage();
		ww.Srarchicon().click();
		ww.SearchBar().sendKeys("Study Group");
		try {
			enter();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ww.FirstSelect().click();
	}

}

package org.pagefactory;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.projectbase.BaseClass;

public class SearchWebPage extends BaseClass{
	public static Robot r;

	public SearchWebPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='icon-container']")
	private WebElement Searchicon;
	
	@FindBy(xpath="//input[@class='inline-search-input active']")
	private WebElement Searchbar;
	
	@FindBy(xpath="(//div[@class='sc-82e2ee1d-3 eBNVcY'])[2]")
	private WebElement FirstSelect;
	
	public WebElement Srarchicon() {
		return Searchicon;
		
	}
	public WebElement SearchBar() {
		return Searchbar;
		
	}
	public static void enter() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}
	public WebElement FirstSelect() {
		return FirstSelect;
		
	}
	


}

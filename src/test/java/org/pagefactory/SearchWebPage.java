package org.pagefactory;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.projectbase.BaseClass;

public class SearchWebPage extends BaseClass{
	public static Robot r;
	public static Actions a;

	public SearchWebPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='icon-container']")
	private WebElement Searchicon;
	
	@FindBy(xpath="//input[@class='inline-search-input active']")
	private WebElement Searchbar;
	
	@FindBy(xpath="//input[@class='inline-search-input active']")
	private WebElement Searchbarselect;
	
	@FindBy(xpath="//input[@class='inline-search-input active']")
	private WebElement Searchbarclick;
	
	@FindBy(xpath="//div[@class='sc-82e2ee1d-3 eBNVcY'])[2]")
	private WebElement FirstSelect;
	
	@FindBy(xpath="//button[@aria-haspopup='menu']")
	private WebElement Category;
	
	public WebElement Searchicon() {
		return Searchicon;
		
	}
	public WebElement SearchBar() {
		return Searchbar;
		
	}
	public WebElement Searchbarclick() {
		WebElement element=driver.findElement(By.xpath("//input[@class='inline-search-input active']"));
		a.moveToElement(element).click().perform();
		return FirstSelect;
		
	}
	public WebElement SearchBarSelect() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_A);
		r.keyPress(KeyEvent.VK_DELETE);
		r.keyRelease(KeyEvent.VK_DELETE);
		r.keyRelease(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
		return Searchbarselect;
	}
	public static void enter() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}
	public WebElement FirstSelect() {
		return FirstSelect;
		
	}
	
	public WebElement Categoryy() {
		return Category;
		
	}
	


}

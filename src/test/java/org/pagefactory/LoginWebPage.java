package org.pagefactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.projectbase.BaseClass;

public class LoginWebPage extends BaseClass{
	public LoginWebPage() {
		PageFactory.initElements(driver, this);
	
	}
	
	@FindBy(xpath="(//button[contains(text(),'Log')])[2]")
	private WebElement Login;
	
	@FindBy(xpath="(//button[contains(text(),'Log')])[3]")
	private WebElement Signin;
	
	@FindBy(xpath="//div[@class='sc-a64a6409-0 cYKbIZ']")
	private WebElement mail;
	
	@FindBy(xpath="//input[@type='email']")
	private WebElement username;
	
	@FindBy(xpath="//input[@type='password']")
	private WebElement password;
	
	@FindBy(xpath="//button[@class='Button__ButtonComponent-fzg21e-0 iAroFi btn sc-e94c8a0e-9 sc-5beebd15-2 eaaQUN ijOWvS']")
	private WebElement Continue;
	
	public WebElement Login() {
		return Login;
		
	}
	
	public WebElement Signin() {
		return Signin;
		
	}
	
	public WebElement mail() {
		return mail;
		
		
	}
	
	public WebElement username() {
		return username;
		
	}
	
	public WebElement Continue() {
		return Continue;
		
	}

	public WebElement password() {
		// TODO Auto-generated method stub
		return password;
	}
	
	

}

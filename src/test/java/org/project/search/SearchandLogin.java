package org.project.search;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.projectbase.BaseClass;

public class SearchandLogin extends BaseClass{
	public static void main(String[] args) throws AWTException, IOException, InterruptedException {
		browserLaunch("chrome");
		String url=getintowebsite("https://www.viki.com/");
		System.out.println(url);
		waitwait(10);
		driver.findElement(By.xpath("//div[@class='icon-container']")).click();
		System.out.println(url);

		WebElement search=driver.findElement(By.xpath("//input[@class='inline-search-input active']"));
		searchinto(search,"A Hundred Memories");
		enter();
		driver.findElement(By.xpath("//span[@class='sc-bQtKYq drXoXe']")).click();
		screenshot("1");
		driver.findElement(By.xpath("//button[@aria-label='Play Episode 1']")).click();
		driver.findElement(By.xpath("(//button[contains(text(),'Log in')])[3]")).click();

		driver.findElement(By.xpath("//div[contains(text(),'Continue')]")).click();
		
		WebElement username=driver.findElement(By.xpath("//input[@type='email']"));
		user(username,"jsparshavi@gmail.com");
		
		WebElement password=driver.findElement(By.xpath("//input[@type='password']"));
		pass(password,"Jsparshavi18@");
		
		
		
//		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='Button__ButtonComponent-fzg21e-0 iAroFi btn sc-e94c8a0e-9 sc-5beebd15-2 eaaQUN ijOWvS']")).click();
//		quit();
		
		

	}
 
}

package org.project.search;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.projectbase.BaseClass;

public class HomePage extends BaseClass{
	WebDriver driver;
	//locators
	By cate=By.xpath("//span[contains(text(),'Categories')]");
	By korea=By.xpath("//span[contains(text(),'Korea')]");
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	public void navigatecate() throws InterruptedException {
//		WebDriverWait wait=new WebDriverWait(driver,50);
//		
//		wait.until(ExpectedConditions.elementToBeClickable(cate)).click();
//		driver.findElement(korea).click();
		
		
		// Define a wait period of 10 seconds
		WebDriverWait wait = new WebDriverWait(driver,(50));
		Thread.sleep(1000);

		// Wait for Korea category to be ready after clicking dropdown
		WebElement Category = wait.until(ExpectedConditions.elementToBeClickable(cate));
		Category.click();
		Thread.sleep(5000);
		WebElement koreaCategory = wait.until(ExpectedConditions.elementToBeClickable(korea));
		koreaCategory.click();
	}


}

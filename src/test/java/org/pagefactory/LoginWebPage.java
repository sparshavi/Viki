package org.pagefactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
	
	
	//Data Driven Framework coding start here
	
	public static String excelRead(String filepath,String sheetName,int row,int column) throws IOException {
		File f=new File(filepath);
		    FileInputStream fs = new FileInputStream(filepath);
		    Workbook w = new XSSFWorkbook(fs);
		    Sheet ss = w.getSheet("Sheet1");
		    DataFormatter df = new DataFormatter(); 
		    String value = df.formatCellValue(ss.getRow(row).getCell(column));
		    w.close(); 
		    return value; 
		    
		
	}

	public void logindata() throws IOException {
		// TODO Auto-generated method stub
		String path="C:\\Users\\krish\\eclipse-workspace\\Maventhing\\src\\test\\resources\\DataExcel\\Mail.xlsx";
		username().sendKeys(excelRead("C:\\Users\\krish\\eclipse-workspace\\Maventhing\\src\\test\\resources\\DataExcel\\Mail.xlsx","sheet 1",1,0));
		password().sendKeys(excelRead("C:\\Users\\krish\\eclipse-workspace\\Maventhing\\src\\test\\resources\\DataExcel\\Mail.xlsx","sheet 1",1,1));
//		driver.navigate().refresh();
	    System.out.println("1.LOG-001");
	    System.out.println("To verify user login with valid viki credentials");
	    System.out.println("");

	    System.out.println("2.LOG-002");
	    System.out.println("To verify user login with incorrect password");
	    System.out.println("");

	    System.out.println("3.LOG-003");
	    System.out.println("To verify user login with incorrect Username");
	    System.out.println("");

	    System.out.println("4.LOG-004");
	    System.out.println("To verify user with their Incorrect username, password");


	}
	

}

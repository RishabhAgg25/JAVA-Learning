package Test20251009;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;


public class Question04 extends WebDriverCalling{
static FileInputStream fis;
static Workbook wb;
static Sheet sh;
static Row rw;
static Cell cl;

	public static void main(String[] args) throws Exception {
		// Q4 : WAP to fetch the data from an Excel sheet

		Question04 dvr = new Question04();
		dvr.callChrome("https://www.facebook.com/");		
		dvr.openWorkSheet();
		
		Thread.sleep(3000);
		
		WebElement userID = driver.findElement(By.id("email"));
		userID.sendKeys(dvr.enterUserID());
		
		Thread.sleep(3000);
		
		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys(dvr.enterPassword());
		
		Thread.sleep(3000);
		
		password.sendKeys(Keys.ENTER);
		
	}
	
	public void openWorkSheet() throws Exception {
		fis = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\AutomationClass9PM\\src\\Test20251009\\FacebookCredentials.xlsx");
		wb = WorkbookFactory.create(fis);
		sh = wb.getSheet("Sheet1");		
	}
	
	public String enterUserID() {
		rw = sh.getRow(1);
		cl = rw.getCell(1);
		String value = cl.getStringCellValue();
		System.out.println("UserID : " + value);
		return value;
	}
	
	public String enterPassword() {
		rw = sh.getRow(2);
		cl = rw.getCell(1);
		String value = cl.getStringCellValue();
		System.out.println("Password : " + value);
		return value;
	}
}
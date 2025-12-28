package TestNg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderByExcel extends WebDriverCalling {

	static FileInputStream fis;
	static Workbook wb;
	static Sheet sh;
	static Row rw;
	static Cell cl;
	
	@BeforeMethod
	public void PreRequisites() {
		DataProviderByExcel dvr = new DataProviderByExcel();
		dvr.callChrome("https://www.facebook.com/");
	}
	
	
	@Test(dataProvider="credentials")
	public void login(String user,String pass) throws Exception {
		WebElement id = driver.findElement(By.name("email"));
		id.sendKeys(user);
		
		WebElement pwd = driver.findElement(By.name("pass"));
		pwd.sendKeys(pass);
		
		Thread.sleep(1000);
		
		WebElement eye = driver.findElement(By.className("_9lsa"));
		eye.click();
		
		Thread.sleep(1000);
		
		driver.close();
	}
	
	@DataProvider(name="credentials")
	public Object[][] dataSet() throws Exception {
		callExcelFile();
		
		Object[][] obj = new Object[3][2];
		
		obj[0][0] = sh.getRow(1).getCell(0).getStringCellValue();
		obj[0][1] = sh.getRow(1).getCell(1).getStringCellValue();
		
		obj[1][0] = sh.getRow(2).getCell(0).getStringCellValue();
		obj[1][1] = sh.getRow(2).getCell(1).getStringCellValue();
		
		obj[2][0] = sh.getRow(3).getCell(0).getStringCellValue();
		obj[2][1] = sh.getRow(3).getCell(1).getStringCellValue();
		
		wb.close();
		fis.close();
		return obj;
	}
	
	public void callExcelFile() throws Exception {
		fis = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\AutomationClass9PM\\src\\TestNg\\FB_UserIDs.xlsx");
		wb = WorkbookFactory.create(fis);
		sh = wb.getSheet("Sheet1");
	}
}
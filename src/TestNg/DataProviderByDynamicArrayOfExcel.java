package TestNg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderByDynamicArrayOfExcel extends WebDriverCalling {

	static FileInputStream fis;
	static Workbook wb;
	static Sheet sh;
	static Row rw;
	static Cell cl;
	
	@BeforeMethod
	public void PreRequisites() {
		DataProviderByDynamicArrayOfExcel dvr = new DataProviderByDynamicArrayOfExcel();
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
		
		int rowCount = sh.getPhysicalNumberOfRows();
		int colCount = sh.getRow(0).getPhysicalNumberOfCells();
		
		Object[][] obj = new Object[rowCount - 1][colCount];
		
		for(int i=1 ; i<rowCount ; i++) {
			rw = sh.getRow(i);
			for(int j=0 ; j<colCount ; j++) {
				cl = rw.getCell(j);
				obj[i-1][j] = cl.getStringCellValue();
			}
		}
				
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






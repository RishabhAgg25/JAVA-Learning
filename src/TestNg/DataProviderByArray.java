package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderByArray extends WebDriverCalling {

	@BeforeMethod
	public void preRequisites() {
		DataProviderByArray dvr = new DataProviderByArray();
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
		
		Thread.sleep(3000);
		
		driver.close();
	}
	
	@DataProvider(name="credentials")
	public Object[][] dataSet() {
		String[] username = {"dummyID.01@gmail.com","dummyID.02@gmail.com","dummyID.03@gmail.com"};
		String[] password = {"dummyPass01","dummyPass02","dummyPass03"};
		
		Object[][] obj = new Object[3][2];
		
		obj[0][0] = username[0];
		obj[0][1] = password[0];
		
		obj[1][0] = username[1];
		obj[1][1] = password[1];
		
		obj[2][0] = username[2];
		obj[2][1] = password[2];
		
		return obj;
	}
}
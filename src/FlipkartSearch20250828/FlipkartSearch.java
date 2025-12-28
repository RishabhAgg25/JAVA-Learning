package FlipkartSearch20250828;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import FlipkartAddToCart.ProductSelection;

public class FlipkartSearch extends ProductSelection{

	//private  driver;
	static ProductSelection prodSelect = new ProductSelection();
	WebElement searchText;
	
		public WebDriver searchProd(String p,WebDriver d) throws Exception {//,String product) throws Exception {
			WebDriver driver = d;
			
			searchText = driver.findElement(By.xpath("//input[@type='text']"));
			
			
			searchText.sendKeys(p);
			
			searchText.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
						
			System.out.println("SUCCESSFUL Search!!!!!");
				
			driver = prodSelect.Add(driver);//,product);
			
			return driver;
		}
}
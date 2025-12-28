package FlipkartAddToCart;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductSelection extends AddToCart{
	int counter = 0;	
	
	public WebDriver Add(WebDriver driver) throws Exception { //,String prod
		
		String parentHandle = driver.getWindowHandle();
		String childHandle = "";
		List<WebElement> listOfProducts = null;
		
		System.out.println("Parent Window's Handle : " + parentHandle);
		
		
		listOfProducts = driver.findElements(By.xpath("//div[contains(@class,'Nx9bqj')]"));
		
		
		/*
		 * if(counter == 0) 
		 * listOfProducts = driver.findElements(By.xpath("//a[@class='WKTcLC']")); ////a[@class='rPDeLR']
		 * 
		 * else if(counter == 1)
		 * listOfProducts = driver.findElements(By.xpath("//a[@class='CGtC98']"));
		 * 
		 * else if(counter == 2)
		 * listOfProducts = driver.findElements(By.xpath("//div[@class='_1sdMkc LFEi7Z']"));
		 */
			
		
		/*
		 * System.out.println("counter Value : " + counter);
		 * 
		 * counter++; 
		 * listOfProducts.iterator();
		 */	
		
		/*for(WebElement ele : listOfProducts) {
						
			if(ele.getText().contains(prod)) {
				ele.	*/		
		Thread.sleep(3000);
		WebElement ele = listOfProducts.get(2);
		Thread.sleep(3000);
		ele.click();
				Thread.sleep(3000);
			
				for(String handle : driver.getWindowHandles()) {
					//System.out.println(handle);
					if (!handle.equals(parentHandle)) {
		            
						childHandle = handle;
						System.out.println("Child Handle : " + childHandle);
						driver.switchTo().window(childHandle);
						break;
					}
				}
				
				/*
				 * break; }
				 */
		
		productAddToCart(driver);
		
				/*
				 * if(counter < 4) {
				 * 
				 * }
				 */
		
		driver.switchTo().window(parentHandle);
		return driver;
	}
}

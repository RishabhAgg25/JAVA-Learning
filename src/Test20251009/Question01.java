package Test20251009;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class Question01 extends WebDriverCalling {
 
	public static void main(String[] args) throws Exception  {
		// Q1 : WAP to search in the GOOGLE using CSS.
		
		Question01 dvr = new Question01();
		dvr.callChrome("https://www.google.com/");
		
		Thread.sleep(3000);
		
		WebElement search = driver.findElement(By.cssSelector(".gLFyf"));
		search.sendKeys("Shoes for men");
		search.sendKeys(Keys.ENTER);

		Thread.sleep(3000);
		
		driver.close();
	}
}
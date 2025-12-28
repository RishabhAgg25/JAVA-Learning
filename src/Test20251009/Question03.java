package Test20251009;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;

public class Question03 extends WebDriverCalling{

	public static void main(String[] args) throws Exception {
		// Q3 : WAP to scroll to the bottom of Amazon site.
		
		Question03 dvr = new Question03();
		dvr.callChrome("https:www.amazon.in/");

		Thread.sleep(3000);
		
		WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'Amazon.com, Inc. or its affiliates')]"));
		
		Point loc = ele.getLocation();		
		int x = loc.getX();
		int y = loc.getY();		
		System.out.println("Page can be scrolled Maximum by " + y);
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,3400)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-1000)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,5000)");		
	}
}
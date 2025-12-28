package FlipkartAddToCart;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class AddToCart{	
	
	public static WebDriver productAddToCart(WebDriver driver) throws Exception {
		Thread.sleep(3000);
		captureSS(driver);
		
		driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
		driver.close();
		return driver;
	}
	
	
	public static void captureSS(WebDriver d) throws Exception {
		Date d1 = new Date();
		Date d2 = new Date(d1.getTime());
		String date = d2.toString();
		String newDate = date.replace(":", " ");
		
		TakesScreenshot ss = (TakesScreenshot)d;
		File source = ss.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Admin\\Desktop\\"+newDate+".png");
		FileHandler.copy(source, destination); 
	 }
}
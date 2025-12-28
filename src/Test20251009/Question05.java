package Test20251009;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Question05 extends WebDriverCalling{

	public static void main(String[] args) throws Exception {
		// Q5 : WAP to capture the screenshot and its path using Class , Class-Name , Date & Time
		
		Question05 dvr = new Question05();
		dvr.callChrome("https://www.google.com/");
		String v = dvr.getClass().toString();
		
		dvr.captureSS(driver,v);
		
		Thread.sleep(3000);
		
		dvr.captureSSWithTime(driver);
		
		driver.close();
	}
	
	
	public void captureSS(WebDriver d,String classs) throws Exception { 
		TakesScreenshot ss = (TakesScreenshot)d;
		File source = ss.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Admin\\eclipse-workspace\\AutomationClass9PM\\src\\Test20251009\\"+classs+".jpg");
		FileHandler.copy(source, destination); 
	 }
	
	
	public void captureSSWithTime(WebDriver d) throws Exception { 
		TakesScreenshot ss = (TakesScreenshot)d;
		File source = ss.getScreenshotAs(OutputType.FILE);
		String date = callDate();
		File destination = new File("C:\\Users\\Admin\\eclipse-workspace\\AutomationClass9PM\\src\\Test20251009\\"+date+".jpg");
		FileHandler.copy(source, destination); 
	 }
	
	public String callDate() {
		Date d1 = new Date();
		System.out.println("ePoch formatted Time = " + d1);		//returns ePoch formatted Time
		Date d2 = new Date(d1.getTime());
		System.out.println(d2);
		
		String fileDate = d2.toString().replace(":"," ");
		System.out.println(fileDate);
		
		return fileDate;		
	}
}
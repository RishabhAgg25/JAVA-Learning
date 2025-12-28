package BasicPractice;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CapturingScreenshot {

	static WebDriver driver;
	public static void main(String[] args) throws Exception {

		String website = "https://www.google.com/";
		openBrowser(website);		
		captureSS(driver);
		closeBrowser();
	}
	
	public static void openBrowser(String site) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(site);		
	}
	
	
	public static void captureSS(WebDriver d) throws Exception { 
		TakesScreenshot ss = (TakesScreenshot)d;
		File source = ss.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Admin\\Desktop\\abc.jpg");
		FileHandler.copy(source, destination); 
	 }
	 
	
	public static void closeBrowser() {
		driver.close();
	}

}

package BasicPractice;

import java.net.URL;
import java.util.Iterator;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws Exception {
		String linkName = "";
		WebElement ele;
		int statusCode,count=0;
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		Iterator<WebElement> it = links.iterator();
		
		while(it.hasNext()) {
			ele = it.next();
			linkName = ele.getAttribute("href");
			
			URL checkURL = new URL(linkName);			
			HttpsURLConnection httpConn = (HttpsURLConnection)checkURL.openConnection();
			
			statusCode = httpConn.getResponseCode();
			
			if(statusCode == 200) {
				count++;
				System.out.println(count + " ---> (" + statusCode + ") ---> " + linkName);
			}
		}
		
	}

}

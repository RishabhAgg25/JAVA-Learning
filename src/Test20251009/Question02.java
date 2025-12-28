package Test20251009;


import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Question02 extends WebDriverCalling{

	public static void main(String[] args) throws Exception {
		// Q2 : WAP to find broken links of Amazon site.
		
		int count=0;
		
		Question02 dvr = new Question02();
		dvr.callChrome("https://www.amazon.in/");
		
		Thread.sleep(3000);
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		for(WebElement ele:links) {
			String linkName = ele.getAttribute("href");
			//System.out.println(linkName);
			
			try {
				URL u1 = new URL(linkName);			
				HttpsURLConnection httpConn = (HttpsURLConnection)u1.openConnection();
				httpConn.connect();
				
				int statusCode = httpConn.getResponseCode();
			
				if(statusCode == 200) {
					count++;
					System.out.println(count + " ---> (" + statusCode + ") ---> " + linkName);
				}
			}catch(Exception e) {
				System.out.println(e + " ----> Exception Handled");
			}
		}
	}
}
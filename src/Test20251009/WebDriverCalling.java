package Test20251009;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverCalling {
static WebDriver driver;
	public WebDriver callChrome(String website) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(website);
		return driver;
	}
	
	public WebDriver callEdge(String website) {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(website);
		return driver;
	}
	
	public WebDriver callFirefox(String website) {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(website);
		return driver;
	}
}

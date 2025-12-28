package BasicPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowRootConcept {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.airindia.com/");
		
		Thread.sleep(3000);
		
		WebElement wb = driver.findElement(By.xpath("//ai-radio-group[@class='hydrated']"));
		
		WebElement sRoot = wb.getShadowRoot().findElement(By.cssSelector("input[id='radio0']"));
		
		sRoot.click();
		
		Thread.sleep(3000);
	}
}
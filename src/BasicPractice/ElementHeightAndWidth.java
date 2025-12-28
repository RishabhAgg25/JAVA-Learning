package BasicPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementHeightAndWidth {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		WebElement ele = driver.findElement(By.xpath("//a[.='Amazon Science']"));
		
		Dimension d = ele.getSize();
		
		double h = d.height;
		double w = d.width;
		
		System.out.println("Height : " + h);
		System.out.println("Width : " + w);
	}

}

package FlipkartAddToCart;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import FlipkartSearch20250828.*;

public class FlipkartCalling extends AddToCart{
	static String website = "https://www.flipkart.com/";
	
	public static void main(String[] args) throws Exception {
				
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(website);
		
		
		//Search a PRODUCT via ------"AmazonSearch"------ class
		FlipkartSearch search = new FlipkartSearch();
		String product1 = "nike shoes men sneakers";
		//String prodOneDescription = "Alleyoop Skateboard Shoes";
		String product2 = "iphone";
		//String prodTwoDescription = "White";
		String product3 = "apple airpod";
		//String prodThreeDescription = "49mm Black Titanium"; // with Dark Green Alpine Loop";
		
		search.searchProd(product1,driver);//,prodOneDescription);		
		System.out.println("Shoes Added Successfully");
		
		
		Thread.sleep(1000);
		/*System.out.println("\n\n\n\n");
		System.out.println("Product 1 : " + product1);
		System.out.println("Product 1 Description : " + prodOneDescription);
		System.out.println("Product 2 : " + product2);
		System.out.println("Product 2 Description : " + prodTwoDescription);
		System.out.println("Driver : " + driver);
		System.out.println("\n\n\n\n");*/
		
		
		driver.navigate().to(website);
		search.searchProd(product2,driver);//,prodTwoDescription);
		
		/*System.out.println("\n\n\n\n");
		System.out.println("Product 1 : " + product1);
		System.out.println("Product 1 Description : " + prodOneDescription);
		System.out.println("Product 2 : " + product2);
		System.out.println("Product 2 Description : " + prodTwoDescription);
		System.out.println("\n\n\n\n");*/
		System.out.println("iPhone Added Successfully");
		/*product1 = "";
		prodOneDescription = "";
		product2 = "";
		prodTwoDescription = "";*/
		
		
		Thread.sleep(1000);
		
		driver.navigate().to(website);
		search.searchProd(product3,driver);//,prodThreeDescription);
		System.out.println("Apple AirPods Added Successfully");
		
		/*product1 = "";
		prodOneDescription = "";
		product2 = "";
		prodTwoDescription = "";
		product3 = "";
		prodThreeDescription = "";*/
		
		driver.findElement(By.xpath("//span[.='Cart']")).click();
		Thread.sleep(3000);
		captureSS(driver);	
	}
}
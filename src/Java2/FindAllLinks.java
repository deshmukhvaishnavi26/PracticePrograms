package Java2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindAllLinks {

	public static void main(String[] args) {
		// Find All Links on a Webpage and Print Their Text
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		System.out.println("Total Links: " + links.size());
		
		for(WebElement link : links) {
			
			System.out.println(link.getText());
			
		}

		driver.close();
		driver.quit();
		
	}

}

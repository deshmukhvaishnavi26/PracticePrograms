package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropdownWithoutSelect {

	public static void main(String[] args) {
		// Select a Dropdown Option Without Using Select
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dropdown");
		
		driver.findElement(By.id("dropdown")).click();
		
		List<WebElement> options = driver.findElements(By.tagName("option"));
		
		for(WebElement option : options) {
			
			if(option.getText().equals("Option 2")) {
				option.click();
				System.out.println("Clicked on Option 2");
				break;
			}
			
		}
		
		driver.quit();

	}

}

package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DropdownUsingActions {

	public static void main(String[] args) {
		// Select a Dropdown Option Using Actions Class
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dropdown");
		
		WebElement dropdown = driver.findElement(By.id("dropdown"));
		
		Actions act = new Actions(driver);
		
		act.moveToElement(dropdown)
		.click()
		.sendKeys("Option 2")
		.perform();
		
		System.out.println("Option 2 Selected");
		
		driver.quit();

	}

}

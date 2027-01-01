package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintDropdownOptions {

	public static void main(String[] args) {
		// Print All Dropdown Options
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dropdown");
		
		WebElement dropdown = driver.findElement(By.id("dropdown"));

        Select select = new Select(dropdown);

        List<WebElement> options = select.getOptions();

        System.out.println("Total options: " + options.size());

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        driver.quit();
        
	}

}

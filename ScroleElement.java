package MouseKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScroleElement {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.indiatimes.com/");
		
		Actions actions = new Actions(driver);
		actions.scrollToElement(driver.findElement(By.xpath("//a[text()='About Us']"))).perform();
		
	}

}

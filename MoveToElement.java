package MouseKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {

	public static void main(String[] args) 
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.myntra.com/");
      
      Actions actions = new Actions(driver);
      actions.moveToElement(driver.findElement(By.xpath("//a[@data-group=\"men\"]"))).perform();
      actions.moveToElement(driver.findElement(By.xpath("//a[text()='Sweatshirts']"))).click().perform();
      //actions.moveToElement(driver.findElement(By.xpath("//a[text()='Jackets']"))).click().perform();
      
      
	}

}

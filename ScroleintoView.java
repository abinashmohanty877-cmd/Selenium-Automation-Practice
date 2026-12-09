package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScroleintoView {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.myntra.com/");
	       
	       JavascriptExecutor js=(JavascriptExecutor)driver;
  	       js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//a[text()='Gift Cards']")));
	       js.executeScript("arguments[0].scrollIntoView(false);", driver.findElement(By.xpath("//a[text()='Gift Cards']")));
           

	}

}

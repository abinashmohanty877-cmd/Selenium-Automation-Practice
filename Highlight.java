package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Highlight {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.facebook.com/");
	       
	       JavascriptExecutor js= (JavascriptExecutor)driver;
	       js.executeScript("arguments[0].setAttribute('style','baground:green')",driver.findElement(By.name("email")));
	       Thread.sleep(6000);
	       js.executeScript("arguments[0].setAttribute('style','baground:black')",driver.findElement(By.name("email")));
	       driver.findElement(By.name("email")).sendKeys("abhiii");

	       

	}

}

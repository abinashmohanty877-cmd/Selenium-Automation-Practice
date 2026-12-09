package Chromedriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {

	public static void main(String[] args) throws InterruptedException 
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.flipkart.com/");
      Thread.sleep(2000);
      
      driver.findElement(By.name("q")).sendKeys("iphone 15");
      Thread.sleep(2000);
      
      List<WebElement> allSuggestions = driver.findElements(By.xpath("//span[contains(text(),'iphone 15')]"));
      System.out.println(allSuggestions.size());
      
	}

}

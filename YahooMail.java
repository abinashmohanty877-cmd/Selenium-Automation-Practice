package Chromedriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class YahooMail {

	public static void main(String[] args) throws InterruptedException
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://yahoo.com/");
      driver.findElement(By.name("og")).sendKeys("yahoo");
      Thread.sleep(2000);
      List<WebElement> allSuggestions=driver.findElements(By.xpath("//span[text()='yahoo mail']"));
      System.out.print(allSuggestions.size());
      
      
	}

}

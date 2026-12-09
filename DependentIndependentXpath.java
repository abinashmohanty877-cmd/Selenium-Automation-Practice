package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DependentIndependentXpath {

	public static void main(String[] args)
	{
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.selenium.dev/downloads/");
       try
       {
    	   driver.findElement(By.xpath("//p[text()='Java']/..//a[text()='Changelog']")).click();
       }
       catch(ElementClickInterceptedException e)
       {
    	   
       
       
       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("arguments[0].click()",driver.findElement(By.xpath("//p[text()='Java']/..//a[text()='Changelog']")));
       
      // driver.findElement(By.xpath("//p[text()='Java']/..//a[text()='Changelog']"));
	}

}
}

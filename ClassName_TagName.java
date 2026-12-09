package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName_TagName {

	public static void main(String[] args)
	{
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.facebook.com/");
       
       
       driver.findElement(By.tagName("input")).sendKeys("abhiii");
       driver.findElement(By.tagName("input")).sendKeys("QA");

       
	}

}

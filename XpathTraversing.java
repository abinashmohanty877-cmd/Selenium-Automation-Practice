package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathTraversing {

	public static void main(String[] args)
	{
      ChromeDriver driver = new ChromeDriver();
      driver.get("https://facebook.com/");
      driver.findElement(By.xpath("(/html//input)[1]")).sendKeys("abhi");
      driver.findElement(By.xpath("//body//input[@type='password']")).sendKeys("abhi123");
      
      
	}

}



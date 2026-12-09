package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyPaste {

	public static void main(String[] args)
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.facebook.com");
      
      WebElement email = driver.findElement(By.name("email"));
      email.sendKeys("abinash");
      String emailValue = email.getAttribute("value");
      driver.findElement(By.name("pass")).sendKeys(emailValue);
      if(driver.findElement(By.name("pass")).getAttribute("value").equals("abinash"));
      System.out.print("validated");
	
	}

}

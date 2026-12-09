package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetvalueInsideElement {

	public static void main(String[] args)
	{
      ChromeDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.facebook.com");
      driver.findElement(By.name("email")).sendKeys("abinash");
      System.out.println(driver.findElement(By.name("email")).getAttribute("value"));
      
	}

}

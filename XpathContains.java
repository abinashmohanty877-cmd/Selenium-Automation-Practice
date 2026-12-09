package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContains {

	public static void main(String[] args) throws InterruptedException 
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
      Thread.sleep(3000);
      driver.findElement(By.xpath("//input[contains(@placeholder,'user')]")).sendKeys("abhii");
      driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM')]")).click();
    		  
	}

}

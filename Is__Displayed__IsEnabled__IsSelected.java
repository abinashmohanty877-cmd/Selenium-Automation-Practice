package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Is__Displayed__IsEnabled__IsSelected {

	public static void main(String[] args) throws InterruptedException
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
      Thread.sleep(3000);
      WebElement emailChekbox  = driver.findElement(By.id("domain_a"));
      
      if(emailChekbox.isDisplayed() && emailChekbox.isEnabled())
      {
    	  System.out.print("chekbox is displayed and enabled");
    	  emailChekbox.click();
      }
      if(emailChekbox.isSelected())
    	  System.out.print("chekbox is now selected");
      else
    	  System.out.print("chrkbox is now selected");
    		  
      
	}

}

package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ID {

	public static void main(String[] args)
	{
       WebDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.facebook.com/");
       WebElement emailTextbox = driver.findElement(By.id("_R_c9l6neappb6amH1_"));
       System.out.println("email element is located through id locater");
       emailTextbox.sendKeys("abhinah");
       
       driver.findElement(By.id("_R_c9l6neappb6amH1_")).sendKeys("mohanty");
       
       StringBuffer buffer=new StringBuffer("Test");
       emailTextbox.sendKeys(buffer);
       StringBuilder builder = new StringBuilder("Engineer");
       emailTextbox.sendKeys(builder);
	}
}
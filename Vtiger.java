package Locators;

import org.openqa.selenium.By;
//import org.openqa.selenium.Rectangle;
import org.openqa.selenium.chrome.ChromeDriver;

public class Vtiger {

	public static void main(String[] args)
	{
      ChromeDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://crmaccess.vtiger.com/log-in/?mode=continue");
//      driver.findElement(By.name("username")).sendKeys("abhiiii");
//      String username = driver.findElement(By.name("username")).getAttribute("value");
//      driver.findElement(By.name("password")).sendKeys(username);
//      Rectangle rect = driver.findElement(By.name("username")).getRect();
//      
//      System.out.println(rect.getDimension());
//      System.out.println(rect.getPoint());
//      System.out.println(rect.getWidth());
//      System.out.println(rect.getHeight());
//      System.out.println(rect.width);
//      System.out.println(rect.height);    
//      
//      System.out.println(rect.getX());
//      System.out.println(rect.getY());
//      System.out.println(rect.x);
//      System.out.println(rect.y);
//      
//      driver.findElement(By.xpath("//a[text()='Forgot Password ?']")).click();
//      driver.findElement(By.xpath("//a[text()='Start Free Trial']")).click();
      driver.findElement(By.xpath("//input[@name='username']")).sendKeys("abhiiiii");
      driver.findElement(By.xpath("//input[@class='form-control fs-hide'])[2]")).sendKeys("abhi@123");
      
     // driver.findElement(By.xpath("//button[text()='Sign in']")).click();
      
	}

}

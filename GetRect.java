package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRect {

	public static void main(String[] args)
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://facebook.com/");
      
      WebElement  email = driver.findElement(By.name("email"));
      
      Rectangle r =email.getRect();
      System.out.println(r.getDimension());//(Width.height)
      System.out.println(r.getWidth());
      System.out.println(r.getHeight());
      System.out.println(r.width);
      System.out.println(r.height);
      
      System.out.println(r.getPoint());
      System.out.println(r.getX());
      System.out.println(r.getY());
      System.out.println(r.x);
      System.out.println(r.y);
      
	}

}

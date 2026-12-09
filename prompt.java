package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class prompt {

	public static void main(String[] args) throws InterruptedException
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demo.automationtesting.in/Alerts.html#google_vignette");
      Thread.sleep(7000);
      driver.findElement(By.xpath("//a[@href='#Textbox']")).click();
      driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
      
      driver.switchTo().alert().sendKeys("abhiii whooo");
      driver.switchTo().alert().accept();
      
       System.out.println(driver.findElement(By.xpath("//p[@id='demo1']")).getText());
       if (driver.findElement(By.xpath("//p[@id='demo1']")).getText().equals("Hello abhiii whooo How are you today"))
        
      System.out.println("validated");
	}

}

package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertConfirmation {

	public static void main(String[] args) throws InterruptedException
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demo.automationtesting.in/Alerts.html#google_vignette");
      Thread.sleep(3000);
      driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
      
      System.out.println(driver.switchTo().alert().getText());
      driver.switchTo().alert().accept();
      
      driver.findElement(By.xpath("//a[@href='#CancelTab']")).click();
	}

}

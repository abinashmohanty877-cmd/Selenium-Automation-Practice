package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Myntra {

	public static void main(String[] args) throws InterruptedException 
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.myntra.com/");
      Actions actions = new Actions(driver);
      actions.moveToElement(driver.findElement(By.xpath("//a[@data-group='men']"))).perform();
      actions.moveToElement(driver.findElement(By.xpath("//a[@href='/men-sweaters']"))).click().perform();
      driver.findElement(By.xpath("//div[@class='brand-more']")).click();
      driver.findElement(By.xpath("//input[@placeholder='Search brand']")).sendKeys("levis");
      driver.findElement(By.xpath("//label[@class=' common-customCheckbox']")).click();
      driver.findElement(By.xpath("//span[contains(@class,'FilterDirectory-close')]")).click();
      Thread.sleep(4000);
      actions.dragAndDropBy(driver.findElement(By.id("rootRailThumbLeft")), 23, 0).perform();
      
      
      
      
  }
      
	}



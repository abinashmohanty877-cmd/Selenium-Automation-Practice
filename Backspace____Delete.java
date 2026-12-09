package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Backspace____Delete {

	public static void main(String[] args)throws InterruptedException {
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
      Thread.sleep(5000);
      driver.findElement(By.name("username")).sendKeys("abinash");
      driver.findElement(By.name("username")).sendKeys(Keys.CONTROL,"a");
      driver.findElement(By.name("username")).sendKeys(Keys.BACK_SPACE);
      driver.findElement(By.name("username")).sendKeys(Keys.DELETE);
      
	}

}

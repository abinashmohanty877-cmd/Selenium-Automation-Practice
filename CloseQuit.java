package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.Keys;

public class CloseQuit {

	public static void main(String[] args) {
		
       ChromeDriver driver=new ChromeDriver();
       driver.get("https://www.facebook.com/");
       
       WebElement pwd=driver.findElement(By.xpath("//span[text()='forgotten password?']"));   
       	Actions actions= new Actions(driver);
       	actions.keyDown(Keys.CONTROL).click(pwd).keyUp(Keys.CONTROL).perform();
               	
       	//driver.quit();
       	driver.close();
	}

}

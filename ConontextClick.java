package MouseKeyboard;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ConontextClick {

	public static void main(String[] args) throws AWTException
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.facebook.com/");
      
      Actions actions=new Actions(driver);
      actions.contextClick(driver.findElement(By.xpath("//span[text()='Forgotten password?']"))).perform();
      //actions.contextClick(driver.findElement(By.xpath("//span[text()='Forgotten password?']"))).contextClick().perform();
      
      //action context menu
      Robot robot = new Robot();
      for(int i=0;i<=3;i++)
      {
    	  robot.keyPress(KeyEvent.VK_DOWN);
    	  robot.keyRelease(KeyEvent.VK_DOWN);
    	  robot.delay(2000);
    	
      }
      robot.keyPress(KeyEvent.VK_ENTER);
      robot.keyRelease(KeyEvent.VK_ENTER);     
      
      
      
	}

}

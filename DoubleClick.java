package MouseKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException 
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demoapps.qspiders.com/ui/button?sublist=0");
      Thread.sleep(3000);
      Actions actions = new Actions(driver);
      actions.doubleClick(driver.findElement(By.id("portal"))).doubleClick().perform();
	}

}

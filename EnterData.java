package MouseKeyboard;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class EnterData {

	public static void main(String[] args) throws InterruptedException 
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.facebook.com/");
      Thread.sleep(3000);
      Actions actions = new Actions(driver);
      actions.sendKeys("abinash").sendKeys(Keys.TAB).sendKeys("mohanty").perform();
	}

}

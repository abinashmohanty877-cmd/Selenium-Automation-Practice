package MouseKeyboard;
import java.time.Duration;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Pause {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		Actions actions = new Actions(driver);
        actions.pause(2000).sendKeys("abinash").pause(Duration.ofSeconds(2)).sendKeys(Keys.TAB).sendKeys("mohanty").perform();

	}

}

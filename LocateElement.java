package JavaScript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateElement {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	      Thread.sleep(3000);
	       JavascriptExecutor js =(JavascriptExecutor)driver;
	       js.executeScript("document.getElementById('name').value='abhi';");
	}

}

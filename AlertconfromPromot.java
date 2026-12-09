package JavaScript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertconfromPromot {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.google.com/");
	       
	       JavascriptExecutor  js=(JavascriptExecutor)driver;
	       //js.executeScript("alert('are you sure?')");
	    //   js.executeScript("confirm('are you sure?')");
	       js.executeScript("prompt('what you name?')");


	       
	}

}

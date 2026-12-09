package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisabledElement {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://omayo.blogspot.com/");
	       WebElement textbox=driver.findElement(By.id("tb2"));
	       if(textbox.isEnabled()==true)
	       {
	    	   textbox.sendKeys("abhii");
	       }
	       else
	       {
	    	   JavascriptExecutor js=(JavascriptExecutor)driver;
	    	   js.executeScript("arguments[0].value='abhii'",textbox);


	       }
	       
	}

}

package JavaScript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {

	public static void main(String[] args) throws InterruptedException
	{
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.myntra.com/");
       
       JavascriptExecutor js=(JavascriptExecutor)driver;
       for(int i=0;i<=4;i++)
       {
    	   Thread.sleep(2000);
    	   js.executeScript("window.scrollBy(0,200)");
    	 
       }
       for(int i=0;i<4;i++);
       {
    	   Thread.sleep(2000);
    	   js.executeScript("window.scrollBy(0,-200)");
       }
	}

}

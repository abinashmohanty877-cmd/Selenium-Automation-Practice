package MouseKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {

	public static void main(String[] args)
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://omayo.blogspot.com/p/page3.html");
      
      
      WebElement leftSlider = driver.findElement(By.xpath("//a[@role='slider'])[1]"));
      String stringvalue = leftSlider.getAttribute("aria-valuenow");
      int intvalue = Integer.parseInt(stringvalue);
      
      while(intvalue<400)
      {
    	  Actions actions = new Actions(driver);
    	  actions.dragAndDropBy(leftSlider,5,0).perform();
    	  leftSlider=driver.findElement(By.xpath("//a[@role='slider'])[1]"));
    	  stringvalue = leftSlider.getAttribute("aria-valuenow");
    	  intvalue = Integer.parseInt(stringvalue);
      }
	}

}

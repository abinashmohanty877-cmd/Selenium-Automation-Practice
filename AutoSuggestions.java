package Chromedriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {

	public static void main(String[] args) throws InterruptedException
	{
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://google.com/");
       
       driver.findElement(By.name("q")).sendKeys("selenium");
       Thread.sleep(2000);
       List<WebElement> allSuggestion=driver.findElements(By.xpath("//span[contains(text(),'selenium')]"));
       System.out.println(allSuggestion.size());
       
       for(WebElement ele : allSuggestion)
       {
    	   if(ele.getText().equals("selenium benefits"))
    	   {
    		   ele.click();
    		   break;	
    	   }
       }
	}

}

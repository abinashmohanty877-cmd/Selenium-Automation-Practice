package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {

	public static void main(String[] args)
	{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.mobiscroll.com/calendar/multiple-months");   
        
        
       WebElement monthyear= driver.findElement(By.xpath("//div[@aria-live='polite']"));
       System.out.println(monthyear.getText());
//       String month = monthyear.getText().split("")[0];
//       String year=monthyear.getText().split("")[0];
//       
//        while(!(month.equals("october")&& year.equals("2027")))
//        {
//        	driver.findElement(By.xpath(""));
//        }
   
      
	
	}

}

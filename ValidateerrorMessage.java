package ErrorMessage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidateerrorMessage {

	public static void main(String[] args) throws InterruptedException 
	{
		
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//button[@type='submit']")).click();

			if(driver.findElement(By.xpath("//p[@class='text-red-500 text-sm mt-1'][1]")).getText().equals("Name is required"))
				System.out.println("error text validated");
		
	
			
	}

}

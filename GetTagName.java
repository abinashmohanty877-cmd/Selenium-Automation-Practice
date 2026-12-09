package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTagName {

	public static void main(String[] args)throws InterruptedException	
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demoapps.qspiders.com/ui/link?sublist=0");
      Thread.sleep(3000);
      System.out.print(driver.findElement(By.partialLinkText("k1")).getTagName());
      
		
	}

}

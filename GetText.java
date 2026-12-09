package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText {

	public static void main(String[] args)throws InterruptedException
	{
      ChromeDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demoapps.qspiders.com/ui/link?sublist=0");
      Thread.sleep(3000);
      WebElement kidslink = driver.findElement(By.partialLinkText("k1"));
      System.out.println(kidslink.getText());
      System.out.println(driver.findElement(By.partialLinkText("k1")).getText());
      driver.quit();
	}

}

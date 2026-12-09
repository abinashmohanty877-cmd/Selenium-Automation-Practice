package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Netflix {

	public static void main(String[] args)
	{
       ChromeDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.netflix.com/in/login");
       driver.findElement(By.cssSelector("input[autocomplete='email']")).sendKeys("9668064521");
       driver.findElement(By.xpath("//button[@class='e136yimv2 hcw-ltr-iqcdef-cache-2896cm']"));       
	}

}

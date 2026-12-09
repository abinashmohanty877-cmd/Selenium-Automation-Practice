package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Travering {

	public static void main(String[] args) 
	{
     WebDriver driver= new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://qaautomationlabs.com/testing/checkbox.php");
     
     driver.findElement(By.xpath("/html//div[2]/input[3]")).click();
     
	}

}

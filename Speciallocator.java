package speciallocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ByIdOrName;
import org.openqa.selenium.support.pagefactory.ByAll;

public class Speciallocator {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://crmaccess.vtiger.com/log-in/?mode=continue/");
	       
	       
	       driver.findElement(new ByIdOrName("username")).sendKeys("abhinash");
	       driver.findElement(new ByAll(By.id("username"),By.name("username"),By.xpath("//input[@placeholder='Email address']"))).sendKeys("mohanty");
	}

}

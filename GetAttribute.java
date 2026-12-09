package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	public static void main(String[] args)
	{
        ChromeDriver driver = new ChromeDriver(); 
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        WebElement email = driver.findElement(By.name("q"));
	    System.out.println(email.getAttribute("role"));
	    System.out.println(email.getDomAttribute("role"));
	
	}

}

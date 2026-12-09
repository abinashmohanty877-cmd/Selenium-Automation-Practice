package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmptyBlank {

	public static void main(String[] args) {
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.facebook.com/");
       
       WebElement email=driver.findElement(By.name("email"));
       email.sendKeys("abinash");
       System.out.println(email.getAttribute("value").isEmpty());
       System.out.println(email.getAttribute("value").isBlank());
       
       email.sendKeys("");
       System.out.println(email.getAttribute("value").isEmpty());
       System.out.println(email.getAttribute("value").isBlank());
       
       email.sendKeys("");
       System.out.println(email.getAttribute("value").isEmpty());
       System.out.println(email.getAttribute("value").isBlank());
       

       
       
       
	}

}

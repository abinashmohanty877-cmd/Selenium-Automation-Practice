package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterReturn_withoutClick {

	public static void main(String[] args)throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys("abhi");
        driver.findElement(By.name("password")).sendKeys("abhi@123");
        //driver.findElement(By.name("username")).sendKeys(Keys.ENTER);
        driver.findElement(By.name("password")).sendKeys(Keys.RETURN);
        
        
        
	}

}

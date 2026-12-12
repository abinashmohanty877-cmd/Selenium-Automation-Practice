package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverWait {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); 
	     
	     
	    Wait<WebDriver>wait =new WebDriverWait(driver,Duration.ofSeconds(10));
	    
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        driver.findElement(By.name("username")).sendKeys("abhiii");
        
        
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")));
        wait.until(ExpectedConditions.elementToBeSelected(By.xpath("")));
        wait.until(ExpectedConditions.alertIsPresent());
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("")));
        wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(""), 12));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(""), 10));
        wait.until(ExpectedConditions.numberOfElementsToBeLessThan(By.xpath(""), 100));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        
	   
	}

}

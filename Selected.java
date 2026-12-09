package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selected {

	public static void main(String[] args) throws InterruptedException
	{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoapps.qspiders.com/ui/checkbox?sublist=0");
        Thread.sleep(3000);
        WebElement emailCheckbox=driver.findElement(By.id("domain_a"));
        if(emailCheckbox.isDisplayed()&& emailCheckbox.isEnabled())
        {
        	System.out.println("checkbox is displayed and enabled");
        	emailCheckbox.click();
        }
        if(emailCheckbox.isSelected())
        	System.out.print("checkbox is now selected");
        else
        	System.out.print("checkbox is not selected");
        
        	
	}

}

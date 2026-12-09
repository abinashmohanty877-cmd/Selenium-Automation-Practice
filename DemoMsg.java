package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoMsg {

	public static void main(String[] args) throws InterruptedException
	{
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://www.airindia.com/");
		        Thread.sleep(6000);
		        driver.findElement(By.id("onetrust-accept-btn-handler")).click();

		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        js.executeScript("arguments[0].click()", driver.findElement(By.xpath("//div[contains(@class,'floating-chat-bot-outer-wrapper')]")));
		        Thread.sleep(5000);

		        driver.findElement(By.id("inputChat")).sendKeys("hii iam abhiii can i see youuu");
		        driver.findElement(By.xpath("//img[@alt='send']")).click();
		    }
		
	}



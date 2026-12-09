package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollElement {

	public static void main(String[] args) throws InterruptedException
	{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.irctc.co.in/nget/train-search");
        Thread.sleep(4000);

        driver.findElement(By.xpath("//button[@class='btn btn-primary'][2]")).click();

        WebElement aboutus = driver.findElement(By.xpath("//span[text()='About us']"));

        int x = aboutus.getLocation().getX();
        int y = aboutus.getLocation().getY();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(" + x + "," + y + ")");
    }

	}

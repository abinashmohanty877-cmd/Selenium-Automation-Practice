package Chromedriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathGroupIndex {

	public static void main(String[] args) {
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.myntra.com/");
       
       driver.findElement(By.xpath("(//a[contains(text(),'Mn')])[1] ")).click();
	}

}

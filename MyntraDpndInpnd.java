package Chromedriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyntraDpndInpnd {

	public static void main(String[] args)
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.myntra.com/men-tshirts?");
      driver.findElement(By.xpath("//div[@class='colour-more']" )).click();
      List<WebElement> allColors=driver.findElements(By.xpath("//span[text()='Color']/..//input[@type='checkbox']"));
      System.out.print(allColors.size());
      
        driver.findElement(By.xpath("//div[@class='brand-more']")).click();
        List<WebElement> allBrands = driver.findElements(By.xpath("//span[text()='Brand']/..//input[@type='checkbox']"));
        System.out.print(allBrands.size());
      
        List<WebElement> allDiscounts = driver.findElements(By.xpath("//span[text()='Discount Range']/..//div[@class='common-radioIndicator']"));
        System.out.print(allDiscounts.size());
      
	}

}

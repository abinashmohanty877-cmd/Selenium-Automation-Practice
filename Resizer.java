package MouseKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Resizer {

	public static void main(String[] args) throws InterruptedException
	{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/resizable/");
        Thread.sleep(3000);

    
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));

        Actions action = new Actions(driver);
        action.dragAndDropBy(driver.findElement(By.xpath("//div[contains(@class,'ui-resizable-se')]")), 200, 200).perform();

	}

}

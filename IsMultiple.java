package dropdownlist;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IsMultiple {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(  "https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		Thread.sleep(2000);
		Select select=new Select(driver.findElement(By.id("id=country_code")));
		System.out.print("drop down is multi select:"+select.isMultiple());

	}

}

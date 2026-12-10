package Webtable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class pagination {

	public static void main(String[] args) throws InterruptedException
	{
		
		
		          
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/table/dynamicTable");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Purchased Items']")).click();
		Thread.sleep(3000);
		System.out.println(driver.findElement(By.xpath("//th[text()='SAMSUNG Galaxy']/../td[@class='px-6 py-4'][3]")).getText());
		System.out.println(driver.findElement(By.xpath("//th[text()='SAMSUNG Galaxy']/../td[@class='px-6 py-4'][4]")).getText());
	}
}
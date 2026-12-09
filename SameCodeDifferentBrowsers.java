package webdriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SameCodeDifferentBrowsers {
	public static void test(WebDriver driver)
	{
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		System.out.println(driver.getTitle());
		if(driver.getTitle().equals("Google"));
		System.out.println("title validate");
		System.out.println(driver.getCurrentUrl());
		if(driver.getCurrentUrl().contains("google"));
		System.out.println("url validated");
		driver.quit();
	}
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		SameCodeDifferentBrowsers.test(driver);
		
		WebDriver driver2 = new EdgeDriver();
		SameCodeDifferentBrowsers.test(driver2);
       
	}

}

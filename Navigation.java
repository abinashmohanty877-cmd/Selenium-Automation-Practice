package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation {

	public static void main(String[] args) {
     
		ChromeDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.google.com/");
		driver.navigate().to("http://www.myntra.com");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();	
		
	}

}

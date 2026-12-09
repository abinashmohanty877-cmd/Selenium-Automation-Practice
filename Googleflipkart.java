package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Googleflipkart {

	public static void main(String[] args) {
      ChromeDriver driver=new ChromeDriver();
      driver.navigate().to("http://www.google.com/");
      driver.navigate().to("http://www.flipkart.com/");
      driver.navigate().back();
      driver.navigate().refresh();
	}

}

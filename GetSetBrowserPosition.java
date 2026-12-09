package webdriver;

import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSetBrowserPosition {

	public static void main(String[] args) {
          ChromeDriver driver = new ChromeDriver();
          
          
          Point p = driver.manage().window().getPosition();
          System.out.println(p);
          
          Point point = new Point(100,200);
          
          driver.manage().window().setPosition(point);
          System.out.println(driver.manage().window().getPosition());
          
	}

}

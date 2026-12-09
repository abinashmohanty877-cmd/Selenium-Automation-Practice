package webdriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSetBrowserSize {

	public static void main(String[] args) {
       ChromeDriver driver = new ChromeDriver();
      
       Dimension d = driver.manage().window().getSize();
       System.out.print(d);
       
       Dimension dimension = new Dimension(300,200);
       
       driver.manage().window().setSize(dimension);
       System.out.println(driver.manage().window().getSize());
	}

}

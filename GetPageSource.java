package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;
//how to get the page Source of a web page
public class GetPageSource {	
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
        driver.get("https://facebook.com/");
        System.out.println(driver.getPageSource());
        if(driver.getPageSource().contains("facebook"))
        	System.out.println("facebook text is avaiable");
        

	}

}

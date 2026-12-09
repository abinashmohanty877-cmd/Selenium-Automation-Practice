package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

//how to full screen the web Browser
public class FullscreenWebBrowser {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
        driver.manage().window().fullscreen();

        
	}

}
